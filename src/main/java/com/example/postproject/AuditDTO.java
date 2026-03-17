package com.example.postproject;

import java.time.Instant;

public class AuditDTO {

    private String id;
    private Instant timestamp;
    private String message;

    public AuditDTO() {
    }

    public AuditDTO(String id, Instant timestamp, String message) {
        this.id = id;
        this.timestamp = timestamp;
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

