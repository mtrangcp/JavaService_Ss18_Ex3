package com.btvn.ss18ex3.repository;

import com.btvn.ss18ex3.entity.Order;
import com.btvn.ss18ex3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserOrderByCreatedDateDesc(User user);
}