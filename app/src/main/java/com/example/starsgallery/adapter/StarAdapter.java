package com.example.starsgallery.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.starsgallery.R;
import com.example.starsgallery.beans.Star;
import com.example.starsgallery.service.StarService;

import java.util.ArrayList;
import java.util.List;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {

    private final List<Star> stars;
    private List<Star> starsFilter;
    private final Context context;
    private final NewFilter filter;

    public StarAdapter(Context context, List<Star> stars) {
        this.context = context;
        this.stars = stars;
        this.starsFilter = new ArrayList<>(stars);
        this.filter = new NewFilter();
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.star_item, parent, false);
        StarViewHolder holder = new StarViewHolder(v);

        holder.itemView.setOnClickListener(view -> {
            int position = holder.getBindingAdapterPosition();
            if (position == RecyclerView.NO_POSITION) return;

            Star selectedStar = starsFilter.get(position);

            View popup = LayoutInflater.from(context).inflate(R.layout.star_edit_item, null, false);
            ImageView img = popup.findViewById(R.id.imgStar);
            RatingBar bar = popup.findViewById(R.id.ratingBar);
            TextView idText = popup.findViewById(R.id.tv_id);

            Glide.with(context).load(selectedStar.getImg()).into(img);
            bar.setRating(selectedStar.getStar());
            idText.setText(String.valueOf(selectedStar.getId()));

            AlertDialog dialog = new AlertDialog.Builder(context)
                    .setTitle("Rate")
                    .setMessage("Give a rating between 1 and 5:")
                    .setView(popup)
                    .setPositiveButton("Confirm", (d, w) -> {
                        float rating = bar.getRating();
                        int id = Integer.parseInt(idText.getText().toString());
                        Star star = StarService.getInstance().findById(id);
                        if (star != null) {
                            star.setStar(rating);
                            StarService.getInstance().update(star);
                            notifyItemChanged(holder.getBindingAdapterPosition());
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .create();

            dialog.show();
        });

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star star = starsFilter.get(position);
        Glide.with(context).load(star.getImg()).into(holder.img);
        holder.name.setText(star.getName().toUpperCase());
        holder.stars.setRating(star.getStar());
    }

    @Override
    public int getItemCount() {
        return starsFilter.size();
    }

    @Override
    public Filter getFilter() {
        return filter;
    }

    public static class StarViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView img;
        RatingBar stars;

        public StarViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgStar);
            name = itemView.findViewById(R.id.tvName);
            stars = itemView.findViewById(R.id.rating);
        }
    }

    private class NewFilter extends Filter {

        @Override
        protected FilterResults performFiltering(CharSequence charSequence) {
            List<Star> filtered = new ArrayList<>();
            if (charSequence == null || charSequence.length() == 0) {
                filtered.addAll(stars);
            } else {
                String pattern = charSequence.toString().toLowerCase().trim();
                for (Star s : stars) {
                    if (s.getName().toLowerCase().contains(pattern)) {
                        filtered.add(s);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filtered;
            return results;
        }

        @Override
        protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
            starsFilter = (List<Star>) filterResults.values;
            notifyDataSetChanged();
        }

    }
}