package com.library.libraryfine.service;

import com.library.libraryfine.model.BookRecord;
import com.library.libraryfine.repository.BookRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LibraryService {

    @Autowired
    private BookRecordRepository repository;

    // Issue Book
    public BookRecord issueBook(BookRecord bookRecord) {
        // Check if book is already issued and not yet returned
        java.util.List<BookRecord> activeRecords = repository.findByBookIdAndReturnDateIsNull(bookRecord.getBookId());
        if (!activeRecords.isEmpty()) {
            throw new RuntimeException("Book is already issued and not returned");
        }

        // Check if student has already taken 3 books
        java.util.List<BookRecord> studentActiveRecords = repository.findByStudentIdAndReturnDateIsNull(bookRecord.getStudentId());
        if (studentActiveRecords.size() >= 3) {
            throw new RuntimeException("Student has already taken 3 books. Please return a book first before taking another.");
        }

        return repository.save(bookRecord);
    }

    // Return Book and Calculate Fine
    public BookRecord returnBook(String bookId, LocalDate returnDate) {

        java.util.List<BookRecord> activeRecords = repository.findByBookIdAndReturnDateIsNull(bookId);
        if (activeRecords.isEmpty()) {
            return null;
        }
        if (activeRecords.size() > 1) {
            throw new RuntimeException("Multiple active issue records found for this book ID");
        }

        BookRecord record = activeRecords.get(0);

        if(returnDate.isBefore(record.getIssueDate())) {
            throw new RuntimeException("Return date cannot be before issue date");
        }

        record.setReturnDate(returnDate);

        long daysLate = ChronoUnit.DAYS.between(record.getDueDate(), returnDate);

        if(daysLate > 0) {
            double fine = daysLate * 5;
            record.setFine(fine);
        } else {
            record.setFine(0);
        }

        return repository.save(record);
    }

    // Get All Records (Using Streams)
    public List<BookRecord> getAllRecords() {

        List<BookRecord> records = repository.findAll();

        records.stream()
                .filter(r -> r.getFine() > 0)
                .forEach(r -> System.out.println("Fine pending for Book: " + r.getBookId()));

        return records;
    }
}