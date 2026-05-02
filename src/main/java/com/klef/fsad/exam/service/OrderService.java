package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.model.Order;

public interface OrderService {

    Order addOrder(Order order);

    List<Order> getAllOrders();
}