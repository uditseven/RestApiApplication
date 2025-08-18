package com.example.restapi.controller;

import com.example.restapi.model.Item;
import com.example.restapi.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Marks this class as a REST Controller
@RequestMapping("/api/items") // Base URL for all endpoints in this controller
public class ItemController {

    @Autowired // Injects the ItemService
    private ItemService itemService;

    // Endpoint to get all items (Search Flow - GET /api/items)
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.findAll();
    }

    // Endpoint to get a single item by ID (Search Flow - GET /api/items/{id})
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        return itemService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint to search for items by name (Search Flow - GET /api/items/search?name=...)
    @GetMapping("/search")
    public List<Item> searchItems(@RequestParam String name) {
        return itemService.searchByName(name);
    }

    // Endpoint to add a new item (Add Flow - POST /api/items)
    @PostMapping
    public Item addItem(@RequestBody Item item) {
        return itemService.save(item);
    }

    // Endpoint to delete an item by ID (Delete Flow - DELETE /api/items/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        if (itemService.findById(id).isPresent()) {
            itemService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}