package h3;

public class H3_main {
	public static void main(String[] args) {
	
		Mensch objekt1= new Mensch(); 
		String Name = "Franz"; 
		int  Geburtsjahr = 2006; 
		int Alter = 19 ; 
		
		objekt1.setName(Name);
		objekt1.setGebJahr(Geburtsjahr); 
		objekt1.setAlter();
		
		System.out.println(objekt1.getName());
		System.out.println(objekt1.getGebJahr());
		System.out.println(objekt1.getAlter());
	}

}
