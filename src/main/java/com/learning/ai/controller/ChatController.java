
package com.learning.ai.controller;

import com.learning.ai.dto.ChatApiResponse;
import com.learning.ai.dto.ChatRequest;
import com.learning.ai.service.AIChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final AIChatService aiChatService;

    public ChatController(AIChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping
    public ChatApiResponse chat(@Valid @RequestBody ChatRequest request) {
        return aiChatService.chat(request.question());
    }
}