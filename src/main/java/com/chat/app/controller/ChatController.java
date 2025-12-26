package com.chat.app.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.chat.app.model.ChatMessage;

/** 
 * 
 * going to handle all the incoming messages coming from front-end and also broad-cast it all the clients**
 */
@Controller
public class ChatController {
	// when msg sent to /// /app/sendMessage /// it is send to /// /topic/messages ///
	@MessageMapping("/sendMessage")
	@SendTo("/topic/messages")
	public ChatMessage sendMessage(ChatMessage message) {
		return message;
		
	}
	
	@GetMapping("chat")
	public String chat() {
		return "chat";
	}

}
