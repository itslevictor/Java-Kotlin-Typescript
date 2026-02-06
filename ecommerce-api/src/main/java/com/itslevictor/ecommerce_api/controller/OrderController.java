package com.itslevictor.ecommerce_api.controller;

import com.itslevictor.ecommerce_api.model.Order;
import com.itslevictor.ecommerce_api.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders") // Rota da sua "página"
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Order> getAll() {
        return repository.findAll(); // Busca todos os pedidos do Postgres (SQL)
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return repository.save(order); // Salva um novo pedido
    }
}