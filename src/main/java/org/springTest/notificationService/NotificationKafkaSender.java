package org.springTest.notificationService;

import org.springTest.dto.NotificationEmailDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationKafkaSender {

    private final Notification notificationService;

    public NotificationKafkaSender(Notification notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "notification-email1", groupId = "my-group")
    public void listen(NotificationEmailDto dto) {
        notificationService.sendUserCreatedEmail(dto);
    }
}