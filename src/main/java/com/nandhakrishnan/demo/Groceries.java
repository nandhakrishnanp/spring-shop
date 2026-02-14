package com.nandhakrishnan.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Groceries {
    @Id
    public String id;
    public String name;
    public Integer quantity;

    public Groceries() {
    }

    public Groceries(String id, String name, Integer q) {
        this.id = id;
        this.name = name;
        this.quantity = q;
    }


}
