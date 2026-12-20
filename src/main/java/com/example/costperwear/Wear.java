package com.example.costperwear;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Wear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Item item;

    private LocalDate wornOn;

    protected Wear() { }

    public Wear(Item item, LocalDate wornOn) {
        this.item = item;
        this.wornOn = wornOn;
    }
}