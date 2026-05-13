package com.example.reycyclerviuwtugad4semester2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ItemAdaptor extends RecyclerView.Adapter<ItemAdaptor.ViewHolder> {

    private Context context;
    private ArrayList<ItemData> values;
    private LayoutInflater inflater;

    public ItemAdaptor(Context context, ArrayList<ItemData> values) {
        this.context = context;
        this.values = values;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ItemAdaptor.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAdaptor.ViewHolder holder, int position) {
        final ItemData data = values.get(position);

        holder.titleText.setText(data.ItemTitle);
        holder.subText.setText(data.ItemSubtitle);

        // Klik biasa untuk memunculkan Toast
        holder.itemView.setOnClickListener(v ->
                Toast.makeText(context, "Anda memilih " + data.ItemTitle, Toast.LENGTH_SHORT).show()
        );

        // ✅ Tahan (Long Click) untuk menghapus data secara langsung
        holder.itemView.setOnLongClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                String title = values.get(currentPosition).ItemTitle;
                values.remove(currentPosition);
                notifyItemRemoved(currentPosition);
                notifyItemRangeChanged(currentPosition, values.size());
                Toast.makeText(context, title + " dihapus", Toast.LENGTH_SHORT).show();
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return values.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView titleText;
        TextView subText;

        public ViewHolder(View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.Text1);
            subText = itemView.findViewById(R.id.Text2);
        }
    }
}