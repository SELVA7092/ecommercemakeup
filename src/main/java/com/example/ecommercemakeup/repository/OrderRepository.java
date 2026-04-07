package com.example.ecommercemakeup.repository;

import com.example.ecommercemakeup.model.Order;
import com.example.ecommercemakeup.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}