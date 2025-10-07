package dev.teiior.portfolio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {

    @GetMapping("/status")
    public String status() {
        return "✅ Portfolio project is running!";
    }
}