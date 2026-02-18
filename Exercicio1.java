package aulaJPA.aula1;

import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		// Variáveis
		String nome;
		int idade;

// Instaciar classe Scanner
		Scanner ler = new Scanner(System.in);
		// dados
		System.out.println("Informe o seu Nome: ");
		nome = ler.next();

		System.out.println("Informe a sua Idade: ");
		idade = ler.nextInt();

		// Saida
		System.out.println("O resultado é: " + nome + " a sua idade é: " + idade);

	}

}
