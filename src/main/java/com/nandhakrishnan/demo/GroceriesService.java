package com.nandhakrishnan.demo;

import java.util.List;

import org.springframework.stereotype.Service;
@Service
public class GroceriesService {
    private GroceriesRepository groceriesRepository;

    public GroceriesService(GroceriesRepository groceriesRepository) {
        this.groceriesRepository = groceriesRepository;
    }

    public void addGroceries(String id, String name, Integer quantity) {
        if (groceriesRepository.existsById(id)) {
            throw new IllegalArgumentException("Grocery with id '" + id + "' already exists");
        }
        groceriesRepository.save(new Groceries(id, name, quantity));
    }

    public List<Groceries> getAllGroceries() {
        return groceriesRepository.findAll();
    }


}
