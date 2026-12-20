package com.example.costperwear;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal price;
    private String category;
    private LocalDate purchaseDate;

    @OneToMany(mappedBy = "item")
    private List<Wear> wears = new ArrayList<>();

    public int getWearCount() {
        return wears.size();
    }

    public BigDecimal getCostPerWear() {
        if (wears.isEmpty()) {
            return null;
        }
        return price.divide(BigDecimal.valueOf(wears.size()), 2, RoundingMode.HALF_UP);
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
}