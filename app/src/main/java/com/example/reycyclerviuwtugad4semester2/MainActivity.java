package com.example.reycyclerviuwtugad4semester2;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<ItemData> itemValues;
    private RecyclerView recyclerView;
    private ItemAdaptor itemAdapter;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fab_add);
        
        itemValues = new ArrayList<>();

        // Data awal
        for (int i = 1; i <= 5; i++) {
            ItemData data = new ItemData();
            data.ItemTitle = "Data Awal " + i;
            data.ItemSubtitle = "Ini adalah deskripsi data ke-" + i;
            itemValues.add(data);
        }

        itemAdapter = new ItemAdaptor(this, itemValues);

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(itemAdapter);
        }

        // Set listener untuk tombol add
        if (fabAdd != null) {
            fabAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    addData();
                }
            });
        }
    }

    private void addData() {
        int newSize = itemValues.size() + 1;
        ItemData item = new ItemData();
        item.ItemTitle = "Data Baru " + newSize;
        item.ItemSubtitle = "Deskripsi data baru ke-" + newSize;

        itemValues.add(item);
        // Memberitahu adapter bahwa ada data baru di posisi paling bawah
        itemAdapter.notifyItemInserted(itemValues.size() - 1);
        // Scroll ke posisi paling bawah agar data baru terlihat
        recyclerView.scrollToPosition(itemValues.size() - 1);
    }
}