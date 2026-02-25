package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private LinearLayout layoutEmpty;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Link the XML layout
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // Initialize views
        layoutEmpty = view.findViewById(R.id.layout_empty);
        recyclerView = view.findViewById(R.id.recycler_dashboard);

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Check for old user data (Logic)
        checkUserStatus();

        return view;
    }

    private void checkUserStatus() {
        // This is where you will eventually check your Database (SQLite/Room)
        // For now, we use a dummy list to simulate an "Old User" vs "New User"
        List<String> medicines = new ArrayList<>();

        // UNCOMMENT the line below to test "Old User" view (Data exists)
        // medicines.add("Paracetamol - 9:00 AM");

        if (medicines.isEmpty()) {
            // NEW USER: Show empty message, hide list
            layoutEmpty.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            // OLD USER: Hide empty message, show list
            layoutEmpty.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);

            // Here you would set your adapter
            // MyAdapter adapter = new MyAdapter(medicines);
            // recyclerView.setAdapter(adapter);
        }
    }
}