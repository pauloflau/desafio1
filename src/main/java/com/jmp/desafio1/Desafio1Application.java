package com.jmp.desafio1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jmp.desafio1.entities.Pedido;
import com.jmp.desafio1.service.PedidoService;

@SpringBootApplication
public class Desafio1Application implements CommandLineRunner{

	@Autowired
	public PedidoService pedidoService;
	
	public static void main(String[] args) {
		SpringApplication.run(Desafio1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Pedido pedido = new Pedido(1309,95.9,0);
		System.out.println("Valor total: R$ " + pedidoService.total(pedido));		
	}
}
