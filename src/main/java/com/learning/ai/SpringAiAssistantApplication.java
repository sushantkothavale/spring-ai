package com.learning.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringAiAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                SpringAiAssistantApplication.class, args);
    }

    @Bean
    CommandLineRunner inspectBeans(
            ApplicationContext context) {

        return args -> {

            System.out.println("\n===== SPRING AI BEANS =====");

            System.out.println(
                    "ChatModel beans: "
                            + context.getBeansOfType(ChatModel.class)
            );

            System.out.println(
                    "ChatClient beans: "
                            + context.getBeansOfType(ChatClient.class)
            );

            System.out.println("===========================\n");
        };
    }
}
