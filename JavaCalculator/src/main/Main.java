package main;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		double num1;
		double num2;
		double total = 0;
		char operator;
		
		Scanner scanner = new Scanner(System.in);
		System.out.print("What is the first number?  ");
		num1 = scanner.nextDouble();
		System.out.print("What is your second number?  ");
		num2 = scanner.nextDouble();
		System.out.print("What is the operator you would like to use? ");
		operator = scanner.next().charAt(0);
		switch(operator) {
			case '+' -> total = num1 + num2;
			case '-' -> total = num1 - num2;
			case '/' -> total = num1 / num2;
			case '*' -> total = num1 * num2;
			default -> System.out.println("Not a valid operator");
		}
		
		System.out.println("The result is " + total);
		
		scanner.close();
		

	}

}
