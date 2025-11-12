package com.hcltech.poc.order_service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.hcltech.poc.order_service.model.Order;

import com.hcltech.poc.order_service.repository.OrderRepository;

@SpringBootApplication
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class);
	}
	@Bean
	CommandLineRunner initDatabase(OrderRepository orderRepository) {
        return args -> {
            orderRepository.save(new Order("Laptop", 2));
            orderRepository.save(new Order("Mouse", 5));
            orderRepository.save(new Order("Keyboard", 3));
        };
    }

}
