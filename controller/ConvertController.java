package controller;

import lib.gjgeres.pilhaint.Pilha;

public class ConvertController {

	public ConvertController() {
		// TODO Auto-generated constructor stub
		super();
	}

	public String decToBin(int decimal) throws Exception{
		
		Pilha p1 = new Pilha();
				

		int valor = decimal;
		while(valor > 0) {
			int resto = valor % 2;
			p1.push(resto);
			valor = valor / 2;
		}
		StringBuilder binario = new StringBuilder();
		while(!p1.isEmpty()) {
			binario.append(p1.pop());
		}
		if(binario.length() == 0) {
			binario.append("0");
		}
		return binario.toString();		
	}
}
