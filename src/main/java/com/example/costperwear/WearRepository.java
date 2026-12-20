package com.example.costperwear;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface WearRepository extends JpaRepository<Wear, Long> {
    boolean existsByItemIdAndWornOn(Long itemId, LocalDate wornOn);
}