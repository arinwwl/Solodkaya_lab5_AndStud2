package com.example.solodkaya_lab5_andstud.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.solodkaya_lab5_andstud.R;
import com.example.solodkaya_lab5_andstud.model.Tip;

import java.util.List;

public class TipAdapter extends RecyclerView.Adapter<TipAdapter.TipViewHolder> {
    private List<Tip> tips;

    public TipAdapter(List<Tip> tips) {
        this.tips = tips;
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tip, parent, false);
        return new TipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        Tip tip = tips.get(position);
        holder.title.setText(tip.getTitle());
        holder.description.setText(tip.getDescription());
    }

    @Override
    public int getItemCount() {
        return tips.size();
    }

    static class TipViewHolder extends RecyclerView.ViewHolder {
        TextView title, description;

        TipViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tipTitle);
            description = itemView.findViewById(R.id.tipDescription);
        }
    }
}
