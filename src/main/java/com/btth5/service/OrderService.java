package com.btth5.service;

import com.btth5.dto.CheckoutRequest;
import com.btth5.entity.Order;
import com.btth5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    private final PaymentService paymentService;

    private final InventoryService inventoryService;

    public void checkout(CheckoutRequest request) {

        log.info("Bắt đầu tạo đơn hàng");

        Order order = new Order();

        order.setOrderCode(request.getOrderCode());
        order.setTotalAmount(request.getAmount());
        order.setStatus("PENDING");

        orderRepository.save(order);

        log.info("Đơn hàng chuyển sang PENDING");

        paymentService.processPayment(order);

        inventoryService.updateInventory(order);

        order.setStatus("SUCCESS");

        orderRepository.save(order);

        log.info("Checkout thành công");
    }
}
