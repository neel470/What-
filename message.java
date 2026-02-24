package com.example.whatsappclone.models;

public class Message {
    private String messageId;
    private String senderId;
    private String receiverId;
    private String message;
    private String imageUrl;
    private long timestamp;
    private boolean isSeen;
    private String type; // "text", "image", "audio"

    public Message() {
        // Required empty constructor for Firebase
    }

    public Message(String senderId, String receiverId, String message, String type) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.message = message;
        this.type = type;
        this.timestamp = System.currentTimeMillis();
        this.isSeen = false;
    }

    // Getters and Setters
    public String getMessageId() { return messageId; }
    public void setMessageId(String messageId) { this.messageId = messageId; }
    
    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }
    
    public String getReceiverId() { return receiverId; }
    public void setReceiverId(String receiverId) { this.receiverId = receiverId; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    
    public boolean isSeen() { return isSeen; }
    public void setSeen(boolean seen) { isSeen = seen; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}