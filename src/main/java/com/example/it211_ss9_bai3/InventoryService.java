package com.example.it211_ss9_bai3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InventoryService {
    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);
    public void updateStock(String productId, int qty) {
        logger.info("Bắt đầu cập nhật kho cho SP: " + productId + ", SL: " + qty);
    }
}
