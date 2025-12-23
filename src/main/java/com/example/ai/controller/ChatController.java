package com.example.ai.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "AI Chat APIs", description = "LLM chat and streaming endpoints")
public class ChatController {

    private final ChatClient chatClient;

    @Operation(summary = "Chat with LLM (non-streaming)")
    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam String message
    ) {

        String result = chatClient
                .prompt()
                .user(message)
                .call()
                .content();

        return ResponseEntity.ok(result);
    }
}
