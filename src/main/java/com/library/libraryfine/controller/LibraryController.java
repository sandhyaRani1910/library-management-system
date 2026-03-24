package com.library.libraryfine.controller;

import com.library.libraryfine.model.BookRecord;
import com.library.libraryfine.service.LibraryService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/library")
public class LibraryController{

    @Autowired
    private LibraryService service;

    // Open Issue Form Page
    @GetMapping("/issue")
    public String showIssuePage() {
        return "issue";   // loads issueBook.html
    }

    // Process Issue Book Form
    @PostMapping("/issue")
    public String issueBook(@RequestParam String bookId,
                            @RequestParam String studentId,
                            @RequestParam String studentName,
                            @RequestParam String issueDate,
                            Model model) {

        try {
            // Convert date strings to LocalDate
            LocalDate issue = LocalDate.parse(issueDate);
            LocalDate due = issue.plusDays(15);  // Due date is 15 days from issue date

            // Create record object
            BookRecord record = new BookRecord();
            record.setBookId(bookId);
            record.setStudentId(studentId);
            record.setStudentName(studentName);
            record.setIssueDate(issue);
            record.setDueDate(due);

            // Save record using service
            service.issueBook(record);

            // Send data to Thymeleaf page
            model.addAttribute("message", "Book issued successfully");
            model.addAttribute("bookId", bookId);
            model.addAttribute("studentId", studentId);
            model.addAttribute("studentName", studentName);
            model.addAttribute("issueDate", issueDate);
            model.addAttribute("dueDate", due.toString());

            return "issueBook";   // loads issueBook.html
        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
            return "issue";
        }
    }
    // Open Return Form Page
    @GetMapping("/return")
    public String showReturnPage() {
        return "return";
    }

    // Return Book
    @PostMapping("/return")
    public String returnBook(@RequestParam String bookId,
                            @RequestParam String returnDate,
                            Model model) {

        try {

            // Check if fields are empty
            if(bookId == null || bookId.isEmpty() || returnDate == null || returnDate.isEmpty()){
                model.addAttribute("message", "Please enter Book ID and Return Date");
                return "return";
            }

            // Convert date
            LocalDate date = LocalDate.parse(returnDate);

            // Call service
            BookRecord record = service.returnBook(bookId, date);

            // Send result to page
            model.addAttribute("record", record);

            return "returnResult";

        } catch (Exception e) {
            String errorMessage = e.getMessage();
            if (errorMessage != null && errorMessage.contains("Return date cannot be before issue date")) {
                model.addAttribute("message", errorMessage);
            } else {
                model.addAttribute("message", "Book ID not found or invalid date");
            }
            return "return";
        }
    }



    // View All Records
    @GetMapping("/records")
    public String getAllRecords(Model model) {

        List<BookRecord> records = service.getAllRecords();

        model.addAttribute("records", records);

        return "records";
    }
    
}
