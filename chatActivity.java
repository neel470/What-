package com.example.whatsappclone.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.whatsappclone.R;
import com.example.whatsappclone.adapters.MessageAdapter;
import com.example.whatsappclone.models.Message;
import com.example.whatsappclone.models.User;
import com.google.firebase.database.*;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {
    
    private Toolbar toolbar;
    private CircleImageView profileImage;
    private TextView textViewUsername, textViewStatus;
    private RecyclerView recyclerView;
    private EditText editTextMessage;
    private ImageButton buttonAttachment, buttonSend;
    
    private String chatId;
    private User currentUser, otherUser;
    private List<Message> messageList;
    private MessageAdapter messageAdapter;
    private DatabaseReference messagesRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        
        initViews();
        setupToolbar();
        setupRecyclerView();
        setupClickListeners();
        loadMessages();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        profileImage = findViewById(R.id.profileImage);
        textViewUsername = findViewById(R.id.textViewUsername);
        textViewStatus = findViewById(R.id.textViewStatus);
        recyclerView = findViewById(R.id.recyclerViewMessages);
        editTextMessage = findViewById(R.id.editTextMessage);
        buttonAttachment = findViewById(R.id.buttonAttachment);
        buttonSend = findViewById(R.id.buttonSend);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        
        // Get user data from intent
        String username = getIntent().getStringExtra("username");
        String status = getIntent().getStringExtra("status");
        String imageUrl = getIntent().getStringExtra("imageUrl");
        
        textViewUsername.setText(username != null ? username : "User");
        textViewStatus.setText(status != null ? status : "online");
        
        // Load profile image if available
        // Glide.with(this).load(imageUrl).into(profileImage);
    }

    private void setupRecyclerView() {
        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(this, messageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(messageAdapter);
    }

    private void setupClickListeners() {
        buttonSend.setOnClickListener(v -> sendMessage());
        buttonAttachment.setOnClickListener(v -> openAttachment());
        
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }

    private void sendMessage() {
        String messageText = editTextMessage.getText().toString().trim();
        if (!messageText.isEmpty()) {
            Message message = new Message("currentUserId", "otherUserId", messageText, "text");
            messageList.add(message);
            messageAdapter.notifyItemInserted(messageList.size() - 1);
            recyclerView.scrollToPosition(messageList.size() - 1);
            editTextMessage.setText("");
        }
    }

    private void openAttachment() {
        // Open attachment options (gallery, camera, file)
    }

    private void loadMessages() {
        // Load messages from Firebase
        // For demo, add sample messages
        messageList.add(new Message("otherUserId", "currentUserId", "Hello!", "text"));
        messageList.add(new Message("currentUserId", "otherUserId", "Hi there!", "text"));
        messageList.add(new Message("otherUserId", "currentUserId", "How are you?", "text"));
        messageList.add(new Message("currentUserId", "otherUserId", "I'm good, thanks!", "text"));
        messageAdapter.notifyDataSetChanged();
        recyclerView.scrollToPosition(messageList.size() - 1);
    }
}