package dev.gabrielCastelo.GeladeiraIA.controller;

import dev.gabrielCastelo.GeladeiraIA.model.FoodItem;
import dev.gabrielCastelo.GeladeiraIA.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/foods")
public class FoodItemController {

    private final FoodItemService fooditemService;

    public FoodItemController(FoodItemService fooditemService) {
        this.fooditemService = fooditemService;
    }


    @PostMapping
    public ResponseEntity<FoodItem> salvarComida(@RequestBody FoodItem foodItem){
        FoodItem response = fooditemService.save(foodItem);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<FoodItem>> listarComidas(){
        return ResponseEntity.ok(fooditemService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> listarComidapoID(@PathVariable Long id){
        FoodItem response = fooditemService.getById(id);
        return (response != null) ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        String response = fooditemService.deleteById(id);
        return (response != null) ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<FoodItem> patch(@PathVariable Long id, @RequestBody FoodItem foodItem) {
        FoodItem response = fooditemService.patch(id, foodItem);
        return (response != null) ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @PutMapping("/id")
    public ResponseEntity<FoodItem> put(@PathVariable Long id, @RequestBody FoodItem foodItem) {
        FoodItem response = fooditemService.put(id,  foodItem);
        return (response != null) ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }
}