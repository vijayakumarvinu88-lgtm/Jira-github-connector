package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AiTextService {

    @Value("${spring.ai.provider:openai}")
    private String provider;

    public String generateText(String prompt) {
        // Placeholder implementation for Spring AI integration.
        // Replace this with the provider-specific client implementation,
        // such as OpenAI, Cohere, or other supported Spring AI connectors.
        return "[AI provider=" + provider + "] prompt received: " + prompt;
    }
}
