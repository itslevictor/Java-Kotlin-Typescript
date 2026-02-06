package com.itslevictor.ecommerce_api.consumer

import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component

@Component
class OrderConsumer {

    @RabbitListener(queues = ["orders-queue"])
    fun consume(message: String) {
        println("📦 Pedido recebido via RabbitMQ: $message")
        // Aqui você integraria com o MongoDB futuramente
    }
}