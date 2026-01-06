package com.example;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document(collection="events")
public class WebhookEvent {

    @Id
    private String id;
    private String payload;
    private Instant receivedAt;

    public WebhookEvent() {}

    public WebhookEvent(String payload) {
        this.payload = payload;
        this.receivedAt = Instant.now();
    }

    public String getId() { return this.id;}
    public String getPayload() { return this.payload;}
    public Instant getReceivedAt() { return this.receivedAt;}


}
