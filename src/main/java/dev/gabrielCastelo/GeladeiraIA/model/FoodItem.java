package dev.gabrielCastelo.GeladeiraIA.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "food_item")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FoodItem {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String nome;

    @Enumerated(EnumType.STRING)
    private FoodType categoria;

    private Integer quantidade;
    private LocalDateTime validade;
}
