package com.example;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    private final WebhookEventRepository repository;

    public KafkaConsumerService(WebhookEventRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "webhook-events", groupId = "marketing-automation-group")
    public void consume(String message) {
        System.out.println("Kafka consumed: "+ message);

        WebhookEvent event = new WebhookEvent(message);
        this.repository.save(event);

        System.out.println("Saved to MongoDB with id: " + event.getId());
    }
}
