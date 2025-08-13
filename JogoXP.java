package revisao;

import java.util.Scanner;

public class JogoXP {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero;
		
		System.out.println("Informe qual é o total de XP do seu jogador: ");
		numero = ler.nextInt();
	
		if (numero <= 100) {
			System.out.println("O jogador é noob");
		}
			else if (numero <= 500) {
				System.out.println("O jogador é aprendiz");
			}
			else if (numero <= 1000) {
				System.out.println("O jogador é pro");
			}
			else {
				System.out.println("O jogador é lendário");
			}
				ler.close();	
			}
}
