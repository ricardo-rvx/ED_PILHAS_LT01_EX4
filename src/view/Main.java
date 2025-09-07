package view;

import java.util.Scanner;

import controller.ConverteController;
public class Main {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ConverteController cc = new ConverteController();
		int numeroDecimal = -1;
		
        while (numeroDecimal < 0 || numeroDecimal > 1000) {
            try {
            	System.out.println("Insira um numero de 0 a 1000");
                String input = sc.nextLine();
                if (input == null) {
                    System.out.println("Operação cancelada pelo usuário.");
                    return;
                }
                
                numeroDecimal = Integer.parseInt(input);

                if (numeroDecimal > 1000) {
                    System.out.println("Erro: O número deve ser menor ou igual a 1000.");
                }
                if (numeroDecimal < 0) {
                	 System.out.println("Erro: O número deve ser positivo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, insira um número inteiro válido.");
            	numeroDecimal = -1;
            }
        }
        String bin = cc.decToBin(numeroDecimal);
        System.out.println(bin);
        
	}

}
