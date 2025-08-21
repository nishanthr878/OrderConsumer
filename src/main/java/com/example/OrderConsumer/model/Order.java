package com.example.OrderConsumer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String OrderId;
    private String customerId;
    private String sku;
    private int quantity;
    private double amount;

    @Override
    public String toString() {
        return "Order{" +
                "OrderId='" + OrderId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", sku='" + sku + '\'' +
                ", quantity=" + quantity +
                ", amount=" + amount +
                '}';
    }
}
