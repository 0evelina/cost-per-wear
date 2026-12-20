package com.example.costperwear;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class ItemController {

    private final ItemRepository items;
    private final WearRepository wears;

    public ItemController(ItemRepository items, WearRepository wears) {
        this.items = items;
        this.wears = wears;
    }

    @GetMapping("/")
    public String showItems(Model model) {
        model.addAttribute("items", items.findAll());
        return "items";
    }

    @PostMapping("/items")
    public String addItem(@RequestParam String name,
                          @RequestParam BigDecimal price,
                          @RequestParam String category,
                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate purchaseDate) {
        Item item = new Item();
        item.setName(name);
        item.setPrice(price);
        item.setCategory(category);
        item.setPurchaseDate(purchaseDate);
        items.save(item);
        return "redirect:/";
    }

    @PostMapping("/items/{id}/wear")
    public String wearToday(@PathVariable Long id) {
        LocalDate today = LocalDate.now();
        if (!wears.existsByItemIdAndWornOn(id, today)) {
            Item item = items.findById(id).orElseThrow();
            wears.save(new Wear(item, today));
        }
        return "redirect:/";
    }
}