package dev.gabrielCastelo.GeladeiraIA.service;

import dev.gabrielCastelo.GeladeiraIA.model.FoodItem;
import dev.gabrielCastelo.GeladeiraIA.repository.FoodItemRepository;
import dev.gabrielCastelo.GeladeiraIA.utils.FoodItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FoodItemService {

    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    @Transactional
    public FoodItem save(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    public List<FoodItem> getAll() {
        return foodItemRepository.findAll();
    }

    public FoodItem getById(Long id) {
        Optional<FoodItem> response = foodItemRepository.findById(id);
        return response.orElse(null);

    }

    @Transactional
    public String deleteById(Long id){
        Optional<FoodItem> response = foodItemRepository.findById(id);
        if (response.isPresent()){
            foodItemRepository.deleteById(id);
            return "Comida de ID " + id + " deletada com sucesso";
        }
        return null;
    }

    @Transactional
    public FoodItem patch(Long id, FoodItem foodItem) {
        Optional<FoodItem> foodItemOptional = foodItemRepository.findById(id);
        if (foodItemOptional.isPresent()){
            FoodItem patch = FoodItemMapper.patch(foodItemOptional.get(), foodItem);
            return foodItemRepository.save(patch);
        }

        return null;
    }

    public FoodItem put(Long id, FoodItem foodItem) {
        Optional<FoodItem> foodItemOptional = foodItemRepository.findById(id);
        if (foodItemOptional.isPresent()){
            foodItem.setId(id);
            return foodItemRepository.save(foodItem);
        }
        return null;
    }
}
