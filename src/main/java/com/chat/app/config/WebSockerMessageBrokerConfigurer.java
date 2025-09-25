package com.chat.app.config;

import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;

public interface WebSockerMessageBrokerConfigurer {

	void registerStompEndpoints(StompEndpointRegistry registry);

	void ConfigureMessageBroker(MessageBrokerRegistry registry);

}
