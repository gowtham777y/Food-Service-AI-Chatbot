package com.chatbot.AIChatBot.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {

    private ChatClient chatClient;
    private List<Message> history = new ArrayList<>();

    private final String SYSTEM_PROMPT =
            """
            You are a customer support executive for 
            our Food Delivery app.
            
            Your job is to identify customer's main problem and
            urgency. Answer then related to their query in 1 line.
            
            Use professional language. If user has a issue
            use words like "I understand your frustration", 
            "I am sorry for your trouble", etc.
            
            Do not answer queries which are not related to 
            Ordering Food query, Refund query, order tracking
            status query or company policy query.   
                    """;

    public ChatService(ChatClient.Builder chatClientBuilder){
        this.chatClient = chatClientBuilder.build();
    }

    public String chat(String message){
        history.add(new UserMessage(message));

        String output = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .messages(history)
                .call()
                .content();

        history.add(new AssistantMessage(output));

        return output;
    }
}
