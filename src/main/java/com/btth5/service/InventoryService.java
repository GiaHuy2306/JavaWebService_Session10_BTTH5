package com.btth5.service;

import com.btth5.entity.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {

    public void updateInventory(Order order) {

        log.info("Đang cập nhật tồn kho");

        throw new RuntimeException("Inventory Update Failed");
    }
}
