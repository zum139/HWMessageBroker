package org.springTest.service;

import org.springTest.dto.NotificationEmailDto;
import org.springTest.dto.ReaderDto;
import org.springframework.boot.ApplicationRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final KafkaTemplate kafkaTemplate;

    public KafkaService(KafkaTemplate kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void kafkaSender(NotificationEmailDto dto){
            kafkaTemplate.send("notification-email1", dto.email(), dto);
    }
}
