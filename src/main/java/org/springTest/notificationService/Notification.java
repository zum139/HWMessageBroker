package org.springTest.notificationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springTest.dto.NotificationEmailDto;
import org.springframework.stereotype.Service;

@Service
public class Notification {

    private static final Logger log = LoggerFactory.getLogger(Notification.class);

    public void sendUserCreatedEmail(NotificationEmailDto dto) {
        log.info("📧 [KAFKA -> EMAIL] Приветственное письмо отправлено на {} (пользователь: {}, id={})",
                dto.email(), dto.name(), dto.id());
    }

    public void sendUserDeletedEmail(NotificationEmailDto dto) {
        log.info("📧 [REST -> EMAIL] Письмо об удалении аккаунта отправлено на {} (пользователь: {}, id={})",
                dto.email(), dto.name(), dto.id());
    }
}
