package dev.gabrielCastelo.GeladeiraIA.utils;

import dev.gabrielCastelo.GeladeiraIA.model.FoodItem;
import dev.gabrielCastelo.GeladeiraIA.model.FoodType;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class FoodItemMapper {

    public static FoodItem patch(FoodItem atual, FoodItem modificado){

        Long newId = (modificado.getId() != null) ? modificado.getId() : atual.getId();
        String newNome = (modificado.getNome() != null) ? modificado.getNome() : atual.getNome();
        FoodType newCategoria = (modificado.getCategoria() != null) ? modificado.getCategoria() : atual.getCategoria();
        Integer newQuantidade = (modificado.getQuantidade() != null) ? modificado.getQuantidade() : atual.getQuantidade();
        LocalDateTime newValidade = (modificado.getValidade() != null) ? modificado.getValidade() : atual.getValidade();

        return new FoodItem(newId, newNome, newCategoria, newQuantidade, newValidade);

    }

}
