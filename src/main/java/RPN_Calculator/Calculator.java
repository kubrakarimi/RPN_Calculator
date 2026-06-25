package main.java.RPN_Calculator;

import static main.java.RPN_Calculator.ArithmeticToken.*;

public class Calculator
{
	public static final int CALC_DEPTH = 100;
	
	public static String convertToRPN(String expression)
	{
		StringBuilder output = new StringBuilder();
		GenericStack<ArithmeticToken> operators = new GenericStack<>(CALC_DEPTH);
		
		int i = 0;
		
		while (i < expression.length())
		{
			String ch = String.valueOf(expression.charAt(i));
			
			if (Character.isWhitespace(ch.charAt(0)))
			{
				i++;
				continue;
			}
			
			if (Character.isDigit(ch.charAt(0)))
			{
				while (i < expression.length()
						&& Character.isDigit(expression.charAt(i)))
				{
					output.append(expression.charAt(i));
					i++;
				}
				
				output.append(' ');
				continue;
			}
			
			if (isLeftBracket(ch))
			{
				operators.push(LEFT_BRACKET);
			}
			else if (isRightBracket(ch))
			{
				while (!operators.isEmpty()
						&& operators.peek() != LEFT_BRACKET)
				{
					output.append(operators.pop().getSymbol()).append(' ');
				}
				
				operators.pop();
			}
			else if (isOperator(ch))
			{
				ArithmeticToken current = fromString(ch);
				
				while (!operators.isEmpty()
						&& operators.peek().getPrecedence() >= current.getPrecedence())
				{
					output.append(operators.pop().getSymbol()).append(' ');
				}
				
				operators.push(current);
			}
			
			i++;
		}
		
		while (!operators.isEmpty())
		{
			output.append(operators.pop().getSymbol()).append(' ');
		}
		
		return output.toString().trim();
	}
	
	
	public static double evaluate(final String rpnExpression) throws StackUnderflowException
	{
		final GenericStack<Double> stack = new GenericStack<>(rpnExpression.length());
		
		String[] tokens = rpnExpression.split("\\s+");
		
		for (String token : tokens)
		{
			if (token.length() == 1 && isOperator(token))
			{
				double b = stack.pop();
				double a = stack.pop();
				
				stack.push(result(a, b, fromString(token)));
			}
			else
			{
				stack.push(Double.parseDouble(token));
			}
		}
		if (stack.count() != 1)
		{
			throw new IllegalStateException("Invalid expression.");
		}
		return stack.pop();
	}
	
	
	
	private static double result(final double operand1, final double operand2, final ArithmeticToken operator)
	{
		switch (operator)
		{
		case ADD:
			return operand1 + operand2;
		case SUB:
			return operand1 - operand2;
		case MUL:
			return operand1 * operand2;
		case DIV:
			return operand1 / operand2;
		default:
			throw new IllegalArgumentException("Invalid operator: " + operator);
		}
	}
	
	
	
	public static int precedence(final ArithmeticToken operator)
	{
		switch (operator)
		{
		case ADD:
		case SUB:
			return 1;
		case MUL:
		case DIV:
			return 2;
		default:
			return 0;
		}
	}
}
