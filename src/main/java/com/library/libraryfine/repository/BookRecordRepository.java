package com.library.libraryfine.repository;

import com.library.libraryfine.model.BookRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BookRecordRepository extends JpaRepository<BookRecord, Long> {

    // Find an active issue record (not yet returned) for a book
    Optional<BookRecord> findFirstByBookIdAndReturnDateIsNullOrderByIssueDateDesc(String bookId);

    // In case there are multiple active records, allow checking all
    java.util.List<BookRecord> findByBookIdAndReturnDateIsNull(String bookId);

    // Find active records for a student
    java.util.List<BookRecord> findByStudentIdAndReturnDateIsNull(String studentId);

}