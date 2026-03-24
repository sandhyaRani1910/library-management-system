package com.library.libraryfine.controller;

import com.library.libraryfine.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @Autowired
    private LibraryService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/issuePage")
    public String issuePage() {
        return "issue";
    }

    @GetMapping("/returnPage")
    public String returnPage() {
        return "return";
    }

    @GetMapping("/recordsPage")
    public String recordsPage(Model model) {
        model.addAttribute("records", service.getAllRecords());
        return "records";
    }
}