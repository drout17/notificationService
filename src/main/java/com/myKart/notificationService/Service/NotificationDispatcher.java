package com.myKart.notificationService.Service;

import org.springframework.stereotype.Service;
import com.myKart.notificationService.Models.EventPayload;

@Service
public class NotificationDispatcher {

    public void handleEvent(EventPayload event) {
        switch (event.getEventType()) {
            case "ORDER_PLACED" -> sendEmail(event, "📦 Your order has been placed successfully!");
            case "OUT_FOR_DELIVERY" -> sendSms(event, "🚚 Your order is out for delivery!");
            case "DELIVERED" -> sendPush(event, "🎉 Your order has been delivered!");
            default -> System.out.println("⚠️ Unknown event type: " + event.getEventType());
        }
    }

    private void sendEmail(EventPayload event, String message) {
        System.out.println("[EMAIL] to user " + event.getUserId() + " → " + message);
    }

    private void sendSms(EventPayload event, String message) {
        System.out.println("[SMS] to user " + event.getUserId() + " → " + message);
    }

    private void sendPush(EventPayload event, String message) {
        System.out.println("[PUSH] to user " + event.getUserId() + " → " + message);
    }
}