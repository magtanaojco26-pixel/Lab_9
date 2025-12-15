package com.magtan-ao.lab_7.Entity.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.magtan-ao.lab7.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}

