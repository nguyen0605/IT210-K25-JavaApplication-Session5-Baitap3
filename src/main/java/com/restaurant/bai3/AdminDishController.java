package com.restaurant.bai3;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminDishController {
    private final AdminDishService adminDishService;

    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping("/bai3/dishes")
    public String showAdminDishes(Model model) {
        model.addAttribute("dishes", adminDishService.findAll());
        return "bai2/dish-list";
    }

    @GetMapping("/bai3/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return adminDishService.findById(id)
                .map(dish -> {
                    model.addAttribute("dish", dish);
                    return "bai3/edit-dish";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
                    return "redirect:/bai3/dishes";
                });
    }

    @PostMapping("/bai3/edit/{id}")
    public String updateDish(@PathVariable Integer id, @ModelAttribute("dish") Dish dish, RedirectAttributes redirectAttributes) {
        if (adminDishService.findById(id).isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }

        dish.setId(id);
        adminDishService.update(dish);
        return "redirect:/bai3/dishes";
    }
}
