package com.myKart.notificationService.Consumer;

import com.myKart.notificationService.Models.EventPayload;
import com.myKart.notificationService.Service.NotificationDispatcher;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class EventConsumer {

    private final NotificationDispatcher dispatcher;

    public EventConsumer(NotificationDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @KafkaListener(topics = "ecommerce-events", groupId = "notification-service-group")
    public void consume(ConsumerRecord<String, String> record, Acknowledgment ack) {
        try {
            String message = record.value();
            EventPayload event = EventPayload.fromJson(message);

            System.out.println("📥 Received from Kafka: " + event);
            dispatcher.handleEvent(event);

            ack.acknowledge(); // Manual commit after success
        } catch (Exception e) {
            System.err.println("❌ Error processing Kafka message: " + e.getMessage());
        }
    }
}
