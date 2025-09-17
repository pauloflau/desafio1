package com.jmp.desafio1.service;

import org.springframework.stereotype.Service;

@Service
public class FreteService {
	
	public double valorFrete(double valor){
		if (valor <100){
			return 20; 
		}else if (valor>200) {
			return 0.0;
		}else {
			return 12;
		}
	}
}
