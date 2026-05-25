package com.btth5.service;

import com.btth5.entity.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {

    public void processPayment(Order order) {

        log.info("Đang xử lý thanh toán");

        log.info("Thanh toán thành công");
    }
}
