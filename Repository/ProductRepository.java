package com.magtan-ao.lab_7.Entity.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.magtan-ao.lab7.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

