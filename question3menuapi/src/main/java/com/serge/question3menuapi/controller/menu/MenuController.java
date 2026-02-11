package com.serge.question3menuapi.controller.menu;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.serge.question3menuapi.model.menu.MenuItem;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final List<MenuItem> menuItems = new ArrayList<>();

    public MenuController() {
        
        menuItems.add(new MenuItem(1L, "Spring Rolls", "Crispy veg rolls", 5.99, "Appetizer", true));
        menuItems.add(new MenuItem(2L, "Garlic Bread", "Toasted with herbs", 4.50, "Appetizer", true));
        menuItems.add(new MenuItem(3L, "Steak", "Grilled ribeye", 25.00, "Main Course", true));
        menuItems.add(new MenuItem(4L, "Pasta Carbonara", "Creamy egg sauce", 18.50, "Main Course", false));
        menuItems.add(new MenuItem(5L, "Chocolate Cake", "Lava center", 7.00, "Dessert", true));
        menuItems.add(new MenuItem(6L, "Ice Cream", "Vanilla bean", 4.00, "Dessert", true));
        menuItems.add(new MenuItem(7L, "Coffee", "Arabica roast", 3.50, "Beverage", true));
        menuItems.add(new MenuItem(8L, "Fresh Juice", "Orange or Apple", 4.50, "Beverage", true));
    }

    
    @GetMapping
    public List<MenuItem> getAll() {
        return menuItems;
    }

    
    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        return menuItems.stream()
                .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    
    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        return menuItems.stream()
                .filter(m -> m.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    
    @GetMapping("/available")
    public List<MenuItem> getByAvailability(@RequestParam boolean available) {
        return menuItems.stream()
                .filter(m -> m.isAvailable() == available)
                .collect(Collectors.toList());
    }

    
    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        for (MenuItem item : menuItems) {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable()); // Flips true to false, or false to true
                return ResponseEntity.ok(item);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem item) {
        menuItems.add(item);
        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        boolean removed = menuItems.removeIf(m -> m.getId().equals(id));
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}