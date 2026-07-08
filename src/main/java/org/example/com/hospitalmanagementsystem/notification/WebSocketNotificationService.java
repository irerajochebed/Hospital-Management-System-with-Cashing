package org.example.com.hospitalmanagementsystem.notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    public void notifyPatient(String patientEmail, String type, String title, String message, Long referenceId) {
        NotificationPayload payload = NotificationPayload.builder()
                .type(type)
                .title(title)
                .message(message)
                .recipientEmail(patientEmail)
                .referenceId(referenceId)
                .timestamp(LocalDateTime.now())
                .build();

        messagingTemplate.convertAndSendToUser(patientEmail, "/queue/notifications", payload);
        log.info("WebSocket notification sent to patient: {} - {}", patientEmail, type);
    }

    public void notifyDoctor(String doctorEmail, String type, String title, String message, Long referenceId) {
        NotificationPayload payload = NotificationPayload.builder()
                .type(type)
                .title(title)
                .message(message)
                .recipientEmail(doctorEmail)
                .referenceId(referenceId)
                .timestamp(LocalDateTime.now())
                .build();

        messagingTemplate.convertAndSendToUser(doctorEmail, "/queue/notifications", payload);
        log.info("WebSocket notification sent to doctor: {} - {}", doctorEmail, type);
    }

    public void broadcastToAdmins(String type, String title, String message, Long referenceId) {
        NotificationPayload payload = NotificationPayload.builder()
                .type(type)
                .title(title)
                .message(message)
                .referenceId(referenceId)
                .timestamp(LocalDateTime.now())
                .build();

        messagingTemplate.convertAndSend("/topic/admin-notifications", payload);
        log.info("WebSocket broadcast to admins - {}", type);
    }
}
