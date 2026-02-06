package com.itslevictor.ecommerce_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "order_logs") // NoSQL
public class OrderLog {
    @Id
    private String id;
    private Long orderId;
    private String status;
    private LocalDateTime timestamp = LocalDateTime.now();

    public OrderLog(Long orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }
    // Getters...
}