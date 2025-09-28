package com.geeks.lesson_8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class BurgerAdapter extends RecyclerView.Adapter<BurgerAdapter.BurgerViewHolder> {

    private ArrayList<Burgers> burgerList;

    public BurgerAdapter(ArrayList<Burgers> burgerList) {
        this.burgerList = burgerList;
    }

    @NonNull
    @Override
    public BurgerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_burger, parent, false);
        return new BurgerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BurgerViewHolder holder, int position) {
        Burgers burger = burgerList.get(position);

        holder.name.setText(burger.getName());
        holder.price.setText(burger.getPrice());

        Glide.with(holder.itemView.getContext())
                .load(burger.getImageUrl())
                .into(holder.image);
    }

    @Override
    public int getItemCount() {
        return burgerList.size();
    }

    public static class BurgerViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price;

        public BurgerViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.burger_image);
            name = itemView.findViewById(R.id.burger_text);
            price = itemView.findViewById(R.id.price);
        }
    }
}
