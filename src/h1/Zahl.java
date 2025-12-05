package h1;

public class Zahl { 
	public boolean even, small, positive;
	public int num;
	
	 public Zahl(int num) {
		 this.num = num;
	 
	 }
	public void setSmall() {
		if (num< 100) { small = true; }
		else {small =false; }
		}
	
	
	public void setEven() {
		if (Math.abs(num) % 2 == 0) { even = true; }
		else  { even= false; }
	}
	public void setPositive() {
		if (num > 0) {positive= true; }
		else {positive = false; }
		
	}
	public void print () {
	System.out.println ("Die Zahl ist gerade " + even);
	System.out.println("Die Zahl ist kleiner als 100 "+ small);
	System.out.println("Die Zahl ist positiv "+ positive);
	}
	}
	
		
	
