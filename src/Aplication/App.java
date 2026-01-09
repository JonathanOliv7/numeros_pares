package Aplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Quantos numeros voce vai digitar? ");
		int n = sc.nextInt();

		int[] numeros = new int[n];
		List<Integer> numeros_pares = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			System.out.print("digite um numero: ");
			numeros[i] = sc.nextInt();
		}

		for (int i = 0; i < n; i++) {
			if (numeros[i] % 2 == 0) {
				numeros_pares.add(numeros[i]);

			}
		}
		System.out.println("numeros pares:");
		for (int num : numeros_pares) {
			System.out.print(num + " ");
		}
		System.out.println();
		System.out.println("Quantidade de pares = " + numeros_pares.size());
		sc.close();
	}
}
