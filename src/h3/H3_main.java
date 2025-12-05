package h3;

public class H3_main {

	public static void main(String[] args) {
		Mensch a = new Mensch();
		a.setName("Anna");
		a.setGebJahr(2001);
		a.setAlter();
		
		System.out.println(a.getName());
		System.out.println(a.getAlter());
		System.out.println(a.getGebJahr());

	}

}
