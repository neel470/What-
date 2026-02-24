package com.example.whatsappclone.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.whatsappclone.R;
import com.example.whatsappclone.adapters.ChatsAdapter;
import com.example.whatsappclone.models.Chat;
import java.util.ArrayList;
import java.util.List;

public class ChatsFragment extends Fragment {
    
    private RecyclerView recyclerView;
    private ChatsAdapter adapter;
    private List<Chat> chatList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chats, container, false);
        
        recyclerView = view.findViewById(R.id.recyclerViewChats);
        setupRecyclerView();
        loadChats();
        
        return view;
    }

    private void setupRecyclerView() {
        chatList = new ArrayList<>();
        adapter = new ChatsAdapter(chatList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);
    }

    private void loadChats() {
        // Load chats from Firebase
        // For demo, add sample data
        for (int i = 0; i < 10; i++) {
            chatList.add(new Chat());
        }
        adapter.notifyDataSetChanged();
    }
}