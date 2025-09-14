package view;

import javax.swing.JOptionPane;

import controller.ConvertController;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConvertController cc = new ConvertController();
		try {
			String input = JOptionPane.showInputDialog("Digite um número decimal (0 a 1000): ");
			int decimal = Integer.parseInt(input);
			
			if(decimal < 0 || decimal > 1000) {
				JOptionPane.showMessageDialog(null,"Número inválido! Digite entre 0 e 1000");
				return;
			}
			
			String binario = cc.decToBin(decimal);
			JOptionPane.showMessageDialog(null, "Decimal: "+ decimal+"\nBinário: "+binario);
		} catch(Exception e){
			JOptionPane.showMessageDialog(null,"Erro: "+ e.getMessage());			
		}
	}

}
