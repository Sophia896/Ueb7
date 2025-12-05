package h3;

public class Mensch {
    public String name;
    int gebJahr, alter;
    


public void setName (String a) { this.name = a; }
public void setGebJahr (int b) {this.gebJahr =b;}
public void setAlter () {this.alter = 2025 - gebJahr;}
public String getName() {return name;} 							// getter machen es sauberer
public int getGebJahr () {return gebJahr;}
public int getAlter () {return alter;}
}
