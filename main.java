package jogo;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		int op1 ,op2, num1,num2 , soma , resto;
		
		        System.out.println("Digite o nome  do Jogador 1?");
		        String jogador1 = entrada.next();

		        System.out.println("Qual o nome do Jogador 2?");
		        String jogador2 = entrada.next();

		        System.out.println(jogador1 + ", digite 1 para PAR ou 2 para IMPAR:");
		        op1 = entrada.nextInt();

		        System.out.println(jogador2 + ", digite 1 para PAR ou 2 para IMPAR:");
		         op2 = entrada.nextInt();

		        if (op1 == op2) {
		            System.out.println("Erro! Os dois não podem escolher a mesma coisa.");
		            System.out.println("Fim do programa.");
		        }

		      
		        System.out.println("Qual o numero do " + jogador1 + "j"
		        		+ "");
		        num1 = entrada.nextInt();

		        System.out.println("Qual o numero do " + jogador2 + "");
		        num2 = entrada.nextInt();
		        
		         soma = num1 + num2;
		         resto = soma % 2; 

		        System.out.println("A soma deu: " + soma);

		        if (resto == 0) {
		        	
		            if (op1 == 1) {
		                System.out.println("Vencedor: " + jogador1);
		            } else {
		                System.out.println("Vencedor: " + jogador2);
		            }
		        } else {
		            
		            if (op1 == 2) {
		                System.out.println("Vencedor: " + jogador1);
		            } else {
		                System.out.println("Vencedor: " + jogador2);
		         }
		        }
		    }
		}