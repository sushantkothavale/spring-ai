
package com.learning.ai.service;

import com.learning.ai.dto.ChatApiResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class AIChatService {

    private final ChatClient chatClient;

    public AIChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatApiResponse chat(String question) {

        ChatResponse response = chatClient
                .prompt()
                .user(question)
                .call()
                .chatResponse();

        return new ChatApiResponse(
                response.getResult().getOutput().getText(),
                response.getMetadata().getModel()
        );
    }
}