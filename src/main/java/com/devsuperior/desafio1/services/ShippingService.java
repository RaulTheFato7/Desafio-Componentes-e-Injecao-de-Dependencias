package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {


    public double shipment(Order order) {
        if (order.getBasic() < 100) {
            return 20;
        }
        if (order.getBasic() >= 100 && order.getBasic() <= 200) {
            return 12;
        }
        else {
            return 0;
        }
    }
}
