package com.sum.springboot_websocket_chatroom.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import com.sum.springboot_websocket_chatroom.model.ChatMessage;
import com.sum.springboot_websocket_chatroom.model.ChatMessage.MessageType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class WebSocketEventListener {

    private final SimpMessageSendingOperations messageTemplate;

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());

        String username = (String) headerAccessor.getSessionAttributes().get("username");

        if (username != null) {
            log.info("User " + username + " disconnected");

            var chatMessage = ChatMessage.builder()
                                    .type(MessageType.LEAVE)
                                    .sender(username)
                                    .build();

            messageTemplate.convertAndSend("/topic/public", chatMessage);
        }
    }
}
