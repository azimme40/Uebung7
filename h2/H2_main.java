package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
 int [] a = {4,3, 9,7}; 
 int [] b = {4,3, 9,7}; 
 int k = 4;	; 
 int l =3;
  change(a,b, k,l); 
 
 
 
	}
	
	
	public static int [] change (int [] a, int [] b, int start, int end)
	{
		int  [] m = new int [a.length];
		
		
		
		if (end>start && Arrays.compare (a,b) != 0)
		{
			
			for (int i= 0; i<a.length;i++) {
				m [i]  = a [i];
			System.out.println( m [i]);
		
			}
			return m;
			
		}
	
		if (end> start && Arrays.compare (a,b) == 0)
		{
			Arrays.sort(a);
			for (int i= 0; i<a.length;i++) {
				
				m [i]  = a [i];
		
			
			}
			for (int k= start; k < end; k++ )
				
			{
				m[k]= a[k];
				System.out.println(m[k]);
			}
			
			return m;
		}
		else {
			return m; 
		}
	}

	
	
		
	
}
	


