package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		
		int start = 2 ;
		int end = 4;
		int [] a = {2,7,1,9} ;
		int [] b = {2,7,1,9};
		
		int [] ende = change(a,b,start,end);
		System.out.println (Arrays.toString (ende));
	}
	
		
		public static int [] change(int[] a, int[] b, int start, int end) {
			int x = Arrays.compare(a, b);
		
			
			if (end> start && x!= 0) {
				int [] c = Arrays.copyOfRange(a, 0, a.length); 
			  		    	return c; }
			  
			    
			  
			if (end> start && x==0){
				int [] sortiert= Arrays.copyOf(a, a.length);
				Arrays.sort(sortiert);
				int [] teil = Arrays.copyOfRange(sortiert, start, end);
				    	return teil; }
			
			
			if (end<= start)  {int [] leer = new int [0]; 
			return leer;}
			
			return new int [0]; 
			 
				    
				
			
					
			
		}

	}

	
	
	
