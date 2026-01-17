package com.myKart.notificationService.Models;

import com.google.gson.Gson;
import lombok.Data;

@Data
public class EventPayload {
    private String eventType;
    private String orderId;
    private String userId;
    private String timestamp;

    public static EventPayload fromJson(String json) {
        return new Gson().fromJson(json, EventPayload.class);
    }
}
