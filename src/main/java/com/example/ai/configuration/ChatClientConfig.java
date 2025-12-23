package com.example.ai.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder
    ) {
        return builder
                .defaultSystem("""
                        You are a helpful Java backend assistant.
                        Answer clearly and concisely.
                        Keep responses under 100 words.
                        """)
                .build();
    }
}
