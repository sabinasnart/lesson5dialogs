package com.example.lesson5dialogs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder>{
    public interface OnAnimalClickListener {
        void onAnimalClick(Animal animal, int position);
    }

    private LayoutInflater inflater;
    private List<Animal> animals;
    private OnAnimalClickListener clickListener;

    public AnimalAdapter(Context context, List<Animal> animals, OnAnimalClickListener clickListener) {
        this.animals = animals;
        this.inflater = LayoutInflater.from(context);
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int position) {
        View view = inflater.inflate(R.layout.item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = animals.get(position);
        holder.animalName.setText(animal.getName());

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onAnimalClick(animal, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return animals.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView animalName;

        ViewHolder(View view) {
            super(view);
            animalName = view.findViewById(R.id.animalName);
        }
    }
}
