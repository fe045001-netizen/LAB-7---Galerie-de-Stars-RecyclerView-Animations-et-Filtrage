package com.example.starsgallery.service;

import com.example.starsgallery.beans.Star;
import com.example.starsgallery.dao.IDao;
import com.example.starsgallery.R;

import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {
    private final List<Star> stars;
    private static StarService instance;
    private int nextId = 1;

    private StarService() {
        stars = new ArrayList<>();
        seed();
    }

    public static StarService getInstance() {
        if (instance == null) instance = new StarService();
        return instance;
    }

    private void seed() {
        stars.add(new Star(nextId++, "Jhene Aiko", R.drawable.jhene_aiko, 4.5f));
        stars.add(new Star(nextId++, "Drew Starkey", R.drawable.drew_starkey, 4.2f));
        stars.add(new Star(nextId++, "Madelyn Cline", R.drawable.madelyn_cline, 4.7f));
        stars.add(new Star(nextId++, "Jonathan Daviss", R.drawable.jonathan_daviss, 4.8f));
    }

    @Override
    public boolean create(Star o) {
        stars.add(o);
        return true;
    }

    @Override
    public boolean update(Star o) {
        for (Star s : stars) {
            if (s.getId() == o.getId()) {
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setStar(o.getStar());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(Star o) {
        return stars.remove(o);
    }

    @Override
    public Star findById(int id) {
        for (Star s : stars) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    @Override
    public List<Star> findAll() {
        return stars;
    }
}