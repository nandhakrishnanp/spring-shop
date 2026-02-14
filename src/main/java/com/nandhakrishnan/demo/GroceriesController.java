package com.nandhakrishnan.demo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/groceries")
public class GroceriesController {
    private final GroceriesService groceriesService;

    public GroceriesController(GroceriesService groceriesService) {
        this.groceriesService = groceriesService;
    }

    @GetMapping("")
    public List<Groceries> getGroceries(){
        return groceriesService.getAllGroceries();
    }

    @PostMapping("")
    public Groceries addGrocery(@RequestBody Groceries grocery){
        System.out.println(grocery);
        groceriesService.addGroceries(grocery.id, grocery.name, grocery.quantity);
        return grocery;
    }
}
