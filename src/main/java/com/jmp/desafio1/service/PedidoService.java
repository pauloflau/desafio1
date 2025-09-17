package com.jmp.desafio1.service;

import org.springframework.stereotype.Service;

import com.jmp.desafio1.entities.Pedido;

@Service
public class PedidoService {
	FreteService frete;
		
	public PedidoService(FreteService frete) {
		this.frete = frete;
	}

	public double total(Pedido pedido){
		System.out.println("Codigo pedido: " + pedido.getCodigo());
		double pedidoDesconto = pedido.getValor() - (pedido.getValor() * pedido.getDesconto() / 100);
		return pedidoDesconto + frete.valorFrete(pedido.getValor());
	}
	
	public void resultado() {		
	}
}
