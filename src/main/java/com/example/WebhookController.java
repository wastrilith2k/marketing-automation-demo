package com.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WebhookController {

    private final KafkaProducerService kafkaProducer;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public WebhookController(KafkaProducerService kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/webhook")
    public Map<String, Object> receiveWebhook(@RequestBody Map<String, Object> payload) {
        System.out.println("Received webhook: " + payload);
        try {
            String json = objectMapper.writeValueAsString(payload);
            kafkaProducer.sendEvent("webhook-events", json);
        } catch (JsonProcessingException e) {
            System.err.println("Failed to serialize payload: " + e.getMessage());
        }
        return Map.of(
                "status", "received",
                "event", payload
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "healthy");
    }
}