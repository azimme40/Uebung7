package h1;

public class Zahl {

	boolean even; 
	boolean small; 
	boolean positive; 
	int num; 
	
	public void setEven()
	{
		even = false;
		if(num % 2 == 0)
		{
			even = true; 
			
		}
		System.out.println(even);	
	}
	
	public void setSmall()
	{
		small= false; 
		if(num<100)
		{
			small = true; 
		}
		System.out.println(small);
	}
	
	public void setPositive()
	{
		positive = false;
		if(num>0)
		{
			positive = true;
		}
		System.out.println(positive);
	}
	
}
