package com.btvn.ss18ex3.repository;

import com.btvn.ss18ex3.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
