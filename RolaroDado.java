package revisao;

import java.util.Random;

public class RolaroDado {

	public static void main(String[] args) {
		 Random random = new Random();
	        int dado;
	        int tentativas = 0;

	        do {
	            dado = random.nextInt(6) + 1;
	            tentativas++;
	            System.out.println("Você rolou: " + dado);
	        } while (dado != 6);

	        System.out.println("Saiu 6! Total de tentativas: " + tentativas);
	    }
	}