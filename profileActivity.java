package com.example.whatsappclone.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.example.whatsappclone.R;
import com.example.whatsappclone.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileActivity extends AppCompatActivity {
    
    private CircleImageView profileImage;
    private TextView textViewChangePhoto;
    private EditText editTextUsername, editTextStatus;
    private Button buttonSave;
    
    private Uri imageUri;
    private FirebaseAuth mAuth;
    private DatabaseReference userRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        
        mAuth = FirebaseAuth.getInstance();
        userRef = FirebaseDatabase.getInstance().getReference("users")
            .child(mAuth.getCurrentUser().getUid());
        
        initViews();
        setupClickListeners();
        loadUserData();
    }

    private void initViews() {
        profileImage = findViewById(R.id.profileImage);
        textViewChangePhoto = findViewById(R.id.textViewChangePhoto);
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextStatus = findViewById(R.id.editTextStatus);
        buttonSave = findViewById(R.id.buttonSave);
    }

    private void setupClickListeners() {
        textViewChangePhoto.setOnClickListener(v -> openImagePicker());
        
        buttonSave.setOnClickListener(v -> saveProfile());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePickerLauncher.launch(intent);
    }

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
        new ActivityResultContracts.StartActivityForResult(),
        result -> {
            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                imageUri = result.getData().getData();
                profileImage.setImageURI(imageUri);
            }
        });

    private void loadUserData() {
        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                User user = snapshot.getValue(User.class);
                if (user != null) {
                    editTextUsername.setText(user.getUsername());
                    editTextStatus.setText(user.getStatus());
                    // Load profile image with Glide if available
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Failed to load profile", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveProfile() {
        String username = editTextUsername.getText().toString().trim();
        String status = editTextStatus.getText().toString().trim();
        
        if (username.isEmpty()) {
            editTextUsername.setError("Username cannot be empty");
            return;
        }
        
        // Update user data in Firebase
        userRef.child("username").setValue(username);
        userRef.child("status").setValue(status);
        
        // Upload new profile image if selected
        if (imageUri != null) {
            // Upload to Firebase Storage
            Toast.makeText(this, "Profile updated with new photo", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Profile updated", Toast.LENGTH_SHORT).show();
        }
        
        finish();
    }
}