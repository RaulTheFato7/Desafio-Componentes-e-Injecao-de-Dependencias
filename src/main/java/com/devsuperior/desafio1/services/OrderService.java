package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    ShippingService shippingService;

    public double total(Order order) {
        double discountAmount = order.getBasic() * (order.getDiscount() / 100);
        double basicWDiscount = order.getBasic() - discountAmount;

        double shipping = shippingService.shipment(order);
        return basicWDiscount + shipping;

    }
}
