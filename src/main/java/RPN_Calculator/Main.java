package main.java.RPN_Calculator;

import java.util.Scanner;

public class Main
{
	public static void main(final String[] args) throws StackUnderflowException
	{
		final Scanner scanner = new Scanner(System.in);
		System.out.println("Please enter the expression: ");
		final String expression = scanner.nextLine();
		final String rpnExpression = Calculator.convertToRPN(expression);
		System.out.println("Reverse Polish notation: " + rpnExpression);
		final int result = (int) Calculator.evaluate(rpnExpression);
		System.out.println("Result: " + result);
	}
}
