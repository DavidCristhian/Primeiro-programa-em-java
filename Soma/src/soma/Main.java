package soma;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		Calculadora calc = new Calculadora();
		
		System.out.print("Digite o primeiro número: ");
		int num1 = input.nextInt();
		
		System.out.print("Digite o segundo número: ");
		int num2 = input.nextInt();
		
		int resultadoSoma = calc.somar(num1,num2);
		
		System.out.print("A soma é: " + resultadoSoma);
		
		input.close();
	}
}
