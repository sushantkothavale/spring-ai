package com.learning.ai.service;

import com.learning.ai.dto.ChatApiResponse;
import com.learning.ai.config.AssistantProperties;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

@Service
public class AIChatService {

    private final ChatClient chatClient;
    private final ResourceLoader resourceLoader;
    private final AssistantProperties assistantProperties;

    private static final String PROMPT_PATH =
            "classpath:prompts/java-assistant.st";

    public AIChatService(
            ChatClient chatClient,
            ResourceLoader resourceLoader,
            AssistantProperties assistantProperties) {

        this.chatClient = chatClient;
        this.resourceLoader = resourceLoader;
        this.assistantProperties = assistantProperties;
    }

    public ChatApiResponse chat(String question) {
        Resource promptResource =
                resourceLoader.getResource(PROMPT_PATH);

        ChatResponse response = chatClient
                .prompt()
                .system(s -> s
                        .text(promptResource)
                        .param("role", assistantProperties.role())
                        .param("expertise", assistantProperties.expertise()))
                .user(question)
                .call()
                .chatResponse();

        return new ChatApiResponse(
                response.getResult().getOutput().getText(),
                response.getMetadata().getModel()
        );
    }
}