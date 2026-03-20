package com.chat.chat_app.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.chat.chat_app.model.ChatMessage;

@Controller
public class ChatController {
	
	@MessageMapping("/sendMessage")
	@SendTo("/topic/messages")
	public ChatMessage sendMessage(@Payload ChatMessage message) {
		System.out.println("Received: " + message.getSender() + " " + message.getContent());
		return message;
		
	}
	
	@GetMapping("chat")
	public String chat() {
		return "chat";
	}
}

//it will handle all chats coming from client