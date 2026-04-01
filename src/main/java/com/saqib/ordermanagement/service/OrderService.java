package com.saqib.ordermanagement.service;

import com.saqib.ordermanagement.model.Order;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {
    private final Map<Long, Order> orders = new HashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    public OrderService() {
        create(new Order(null, "John Doe", "Laptop", 2, "NEW"));
        create(new Order(null, "Jane Smith", "Mouse", 5, "PROCESSING"));
    }

    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    public Order findById(Long id) {
        return orders.get(id);
    }

    public Order create(Order order) {
        long id = counter.getAndIncrement();
        order.setId(id);
        if (order.getStatus() == null || order.getStatus().isBlank()) {
            order.setStatus("NEW");
        }
        orders.put(id, order);
        return order;
    }

    public Order update(Long id, Order updated) {
        Order existing = orders.get(id);
        if (existing == null) {
            return null;
        }
        existing.setCustomerName(updated.getCustomerName());
        existing.setProductName(updated.getProductName());
        existing.setQuantity(updated.getQuantity());
        existing.setStatus(updated.getStatus());
        return existing;
    }

    public boolean delete(Long id) {
        return orders.remove(id) != null;
    }
}
