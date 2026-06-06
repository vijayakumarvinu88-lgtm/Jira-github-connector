package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.AiTextService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final CustomerRepository customerRepository;
    private final AiTextService aiTextService;

    public ApiController(CustomerRepository customerRepository, AiTextService aiTextService) {
        this.customerRepository = customerRepository;
        this.aiTextService = aiTextService;
    }

    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> customers() {
        return ResponseEntity.ok(customerRepository.findAll());
    }

    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Hello from Spring Boot with JPA, Security, and AI support.");
    }

    @PostMapping("/ai")
    public ResponseEntity<String> generateAiResponse(@RequestParam String prompt) {
        return ResponseEntity.ok(aiTextService.generateText(prompt));
    }
}
