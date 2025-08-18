package com.example.restapi.repository;

import com.example.restapi.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// JpaRepository provides out-of-the-box methods for common database operations
// such as findById, findAll, save, deleteById, etc.
public interface ItemRepository extends JpaRepository<Item, Long> {

    // Custom method to find items by name.
    // Spring Data JPA automatically generates the query for you based on the method name.
    List<Item> findByNameContainingIgnoreCase(String name);

}