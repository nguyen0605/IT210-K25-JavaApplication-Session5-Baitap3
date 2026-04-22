package com.restaurant.bai3;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDishService {
    private final List<Dish> dishes = new ArrayList<>();

    public AdminDishService() {
        dishes.add(new Dish(1, "Com ga Hoi An", 55000, true));
        dishes.add(new Dish(2, "Pho bo tai", 65000, true));
        dishes.add(new Dish(3, "Bun cha Ha Noi", 60000, false));
        dishes.add(new Dish(4, "Goi cuon tom thit", 45000, true));
    }

    public List<Dish> findAll() {
        return dishes;
    }

    public Optional<Dish> findById(Integer id) {
        return dishes.stream()
                .filter(dish -> dish.getId().equals(id))
                .findFirst();
    }

    public void update(Dish updatedDish) {
        findById(updatedDish.getId()).ifPresent(dish -> {
            dish.setName(updatedDish.getName());
            dish.setPrice(updatedDish.getPrice());
            dish.setAvailable(updatedDish.isAvailable());
        });
    }
}
