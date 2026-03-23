package atividadeJava;

import java.util.Scanner;

public class sistemaDeAutenticação {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

		System.out.print("Digite a senha: ");
		String senha = teclado.nextLine();

		boolean valida = senhaValida(senha);

		if (valida) {
			System.out.println("Senha válida!");
		} else {
			System.out.println("Senha inválida!");
		}

		teclado.close();
	}

	private static boolean senhaValida(String senha) {

		if (senha.length() < 8) {
			return false;
		}

		boolean maiuscula = false;
		boolean minuscula = false;
		boolean numero = false;

		for (int i = 0; i < senha.length(); i++) {
			char c = senha.charAt(i);

			if (Character.isUpperCase(c)) {
				maiuscula = true;
			} else if (Character.isLowerCase(c)) {
				minuscula = true;
			} else if (Character.isDigit(c)) {
				numero = true;
			}
		}

		return maiuscula && minuscula && numero;
	}
}