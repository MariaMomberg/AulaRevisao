package revisao;

import java.util.Scanner;

public class ChatBotAmor {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("Você é legal?");
		String resposta = ler.nextLine();

		if (resposta.equals("sim") || resposta.equals("Sim")) {
			System.out.println("Você merece um bombom ❤️");
		} else {
			System.out.println("Todo mundo tem seus dias 😅");
		}

		ler.close();
	}
}
