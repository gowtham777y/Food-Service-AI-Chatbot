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

    public ChatService(ChatClient.Builder chatClientBuilder){
        this.chatClient = chatClientBuilder.build();
    }

    public String chat(String message){
        history.add(new UserMessage(message));

        String output = chatClient.prompt()
                .messages(history)
                .call()
                .content();

        history.add(new AssistantMessage(output));

        return output;
    }
}
