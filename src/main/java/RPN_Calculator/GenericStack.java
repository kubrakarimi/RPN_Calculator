package main.java.RPN_Calculator;

import java.util.ArrayList;

public class GenericStack<T>
{
	private final ArrayList<T>	data;
	private final int			capacity;
	
	private int					top;
	
	public GenericStack(final int capacity)
	{
		if (capacity <= 0)
		{
			throw new StackOverflowException();
		}
		this.data = new ArrayList<>();
		this.capacity = capacity;
		this.top = 0;
	}
	
	
	
	public void push(final T value) throws StackOverflowException
	{
		top += 1;
		if (top > capacity)
		{
			throw new StackOverflowException();
		}
		this.data.add(value);
	}
	
	
	
	public T pop() throws StackUnderflowException
	{
		if (top <= 0)
		{
			throw new StackUnderflowException();
		}
		top -= 1;
		return data.remove(top);
	}
	
	
	public T peek()
	{
		if (top <= 0)
		{
			throw new StackUnderflowException();
		}
		return data.get(top - 1);
	}
	
	
	public int count()
	{
		return top;
	}
	
	
	
	public boolean isEmpty()
	{
		return top == 0;
	}
}
