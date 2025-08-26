import javax.swing.JOptionPane;
public class CirculoTest {
	
   
	public static void main(String[] args) {
		Circulo c1 = new Circulo();
        System.out.println("=== Círculo con constructor por defecto ===");
        System.out.println("Radio: " + c1.getRadio());
        System.out.println("Área: " + c1.getArea());

        // Usando constructor sobrecargado con radio = 6.55
        Circulo c2 = new Circulo(6.55);
        System.out.println("\n=== Círculo con constructor sobrecargado (radio = 6.55) ===");
        System.out.println("Radio: " + c2.getRadio());
        System.out.println("Área: " + c2.getArea());
        
        
        Circulo c = new Circulo();  
        c.setRadio(8.0);
        c.setColor("verde");
        System.out.println("\n=== Círculo con setters ===");
        System.out.println("Radio: " + c.getRadio());
        System.out.println("Área: " + c.getArea());
	}

}
