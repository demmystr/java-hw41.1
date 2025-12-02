package com.example.demo.service;

import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    // Get order by ID
    public Order getOrder(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Get all orders
    public List<Order> getAll() {
        return repository.findAll();
    }

    // Add new order
    public Order create(Order order) {
        return repository.save(order);
    }

    // Update existing order
    public Order update(Long id, Order updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setTotalCost(updated.getTotalCost());
                    existing.setProducts(updated.getProducts());
                    return repository.save(existing);
                })
                .orElse(null);
    }

    // Delete order
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
