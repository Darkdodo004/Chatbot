package com.example.chatbot_backend.controller;

import com.example.chatbot_backend.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String reply = chatService.getChatResponse(request.get("message"));
        return Map.of("reply", reply);
    }
}