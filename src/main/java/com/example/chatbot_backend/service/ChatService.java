package com.example.chatbot_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getChatResponse(String message) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;
        // Build Gemini request body
        Map<String, Object> textPart = Map.of("text", message);
        Map<String, Object> parts = Map.of("parts", List.of(textPart));
        Map<String, Object> requestBody = Map.of("contents", List.of(parts));

        try {

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(url, requestBody, Map.class);

            // Extract Gemini response text
            List<Map<String, Object>> candidates =
                    (List<Map<String, Object>>) response.getBody().get("candidates");

            Map<String, Object> content =
                    (Map<String, Object>) candidates.get(0).get("content");

            List<Map<String, Object>> responseParts =
                    (List<Map<String, Object>>) content.get("parts");

            return responseParts.get(0).get("text").toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error connecting to Gemini AI.";
        }

    }
}