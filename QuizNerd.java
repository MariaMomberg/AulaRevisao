package revisao;

import java.util.Scanner;

public class QuizNerd {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int pontuacao = 0;

	        System.out.println("Pergunta 1: Qual o nome do protagonista de 'Naruto'?");
	        System.out.println("a) Sasuke");
	        System.out.println("b) Naruto");
	        System.out.println("c) Sakura");
	        String resposta = sc.nextLine();
	        if (resposta.equalsIgnoreCase("b")) {
	            pontuacao++;
	        }

	        System.out.println("Pergunta 2: Qual o console da Sony lançado em 2020?");
	        System.out.println("a) PS5");
	        System.out.println("b) PS4");
	        System.out.println("c) PS3");
	        resposta = sc.nextLine();
	        if (resposta.equalsIgnoreCase("a")) {
	            pontuacao++;
	        }

	        System.out.println("Pergunta 3: Qual série tem o personagem 'Eleven'?");
	        System.out.println("a) Stranger Things");
	        System.out.println("b) The Witcher");
	        System.out.println("c) Breaking Bad");
	        resposta = sc.nextLine();
	        if (resposta.equalsIgnoreCase("a")) {
	            pontuacao++;
	        }

	        System.out.println("Sua pontuação final foi: " + pontuacao + " de 3");
	        sc.close();
	    }
}