package com.nandhakrishnan.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GroceriesRepository extends JpaRepository<Groceries, String> {
     
}
