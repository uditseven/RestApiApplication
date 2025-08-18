package com.example.restapi.service;

import com.example.restapi.model.Item;
import com.example.restapi.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service // Marks this class as a Spring Service
public class ItemService {

    @Autowired // Injects the ItemRepository
    private ItemRepository itemRepository;

    // Service method to get all items
    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    // Service method to get an item by ID
    public Optional<Item> findById(Long id) {
        return itemRepository.findById(id);
    }

    // Service method to search for items by name
    public List<Item> searchByName(String name) {
        return itemRepository.findByNameContainingIgnoreCase(name);
    }

    // Service method to add (save or update) an item
    public Item save(Item item) {
        return itemRepository.save(item);
    }

    // Service method to delete an item by ID
    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }
}