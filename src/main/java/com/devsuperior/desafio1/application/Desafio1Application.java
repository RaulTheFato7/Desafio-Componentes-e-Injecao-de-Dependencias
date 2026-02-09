package com.devsuperior.desafio1.application;

import com.devsuperior.desafio1.entities.Order;
import com.devsuperior.desafio1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;
import java.util.Scanner;

@ComponentScan({"com.devsuperior"})
@SpringBootApplication
public class Desafio1Application implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Desafio1Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Type code: ");
        Integer code = sc.nextInt();
        System.out.println("Type a basic value: ");
        double basic = sc.nextDouble();
        System.out.println("Type an Discount: ");
        double discount = sc.nextDouble();

        Order order = new Order(code, basic, discount);

        System.out.println("Codigo pedido: " + code + "\nValor total: " + orderService.total(order));

        sc.close();
    }
}
