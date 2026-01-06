package com.example;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface WebhookEventRepository extends MongoRepository<WebhookEvent, String> {

}
