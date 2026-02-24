package com.example.whatsappclone.models;

import java.util.ArrayList;

public class Chat {
    private String chatId;
    private ArrayList<String> participants;
    private Message lastMessage;
    private long lastMessageTime;
    private String chatName; // For group chats
    private String chatImage; // For group chats

    public Chat() {
        // Required empty constructor for Firebase
    }

    public Chat(ArrayList<String> participants) {
        this.participants = participants;
        this.lastMessageTime = System.currentTimeMillis();
    }

    // Getters and Setters
    public String getChatId() { return chatId; }
    public void setChatId(String chatId) { this.chatId = chatId; }
    
    public ArrayList<String> getParticipants() { return participants; }
    public void setParticipants(ArrayList<String> participants) { this.participants = participants; }
    
    public Message getLastMessage() { return lastMessage; }
    public void setLastMessage(Message lastMessage) { this.lastMessage = lastMessage; }
    
    public long getLastMessageTime() { return lastMessageTime; }
    public void setLastMessageTime(long lastMessageTime) { this.lastMessageTime = lastMessageTime; }
    
    public String getChatName() { return chatName; }
    public void setChatName(String chatName) { this.chatName = chatName; }
    
    public String getChatImage() { return chatImage; }
    public void setChatImage(String chatImage) { this.chatImage = chatImage; }
}