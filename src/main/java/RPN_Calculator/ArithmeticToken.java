package main.java.RPN_Calculator;

public enum ArithmeticToken
{
	ADD("+", 1), SUB("-", 1), MUL("*", 2), DIV("/", 2), LEFT_BRACKET("(", 0), RIGHT_BRACKET(")", 0);
	
	private final String symbol;
	private final Double precedence;
	
	
	
	ArithmeticToken(final String symbol, final double precedence)
	{
		this.symbol = symbol;
		this.precedence = precedence;
	}
	
	
	public static ArithmeticToken fromString(final String symbol)
	{
		switch (symbol)
		{
		case "+":
			return ADD;
		case "-":
			return SUB;
		case "*":
			return MUL;
		case "/":
			return DIV;
		case "(":
			return LEFT_BRACKET;
		case ")":
			return RIGHT_BRACKET;
		default:
			return null;
		}
	}
	
	public static boolean isOperator(final String token)
	{
		return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token);
	}
	
	public static boolean isBracket(final String symbol)
	{
		return symbol.equals(LEFT_BRACKET.getSymbol()) || symbol.equals(RIGHT_BRACKET.getSymbol());
	}
	
	public static boolean isLeftBracket(final String symbol)
	{
		return symbol.equals(LEFT_BRACKET.getSymbol());
	}
	
	public static boolean isRightBracket(final String symbol)
	{
		return symbol.equals(RIGHT_BRACKET.getSymbol());
	}
	
	public String getSymbol()
	{
		return this.symbol;
	}
	
	public Double getPrecedence()
	{
		return precedence;
	}
	
	
	@Override
	public String toString()
	{
		return symbol;
	}
	
}
