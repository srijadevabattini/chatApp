package com.chat.app.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		//defining a end point in our web app for a websocket connection.
		registry.addEndpoint("/chat").setAllowedOrigins("http://localhost:8080").withSockJS();
	}
	@Override
	public void configureMessageBroker(MessageBrokerRegistry registry) {
		// 1.set message broker 
		// 2.when to  "expect a msg with /app/sendmessage
		//handles a message from topic. 
		// topic is a prefix .topic/chatroom1 (any one included in "topic" will be able to see the msg. 
		registry.enableSimpleBroker("/topic"); 
		registry.setApplicationDestinationPrefixes("/app");
	}

}
