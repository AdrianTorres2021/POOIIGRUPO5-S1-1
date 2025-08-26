import javax.swing.JOptionPane;
public class Circulo {
	 // a. Variables de instancia privadas
    private double radio;
    private String color;

    // Constructor predeterminado (sin argumentos)
    public Circulo() {
        this.radio = 12.5;   // valor por defecto
        this.color = "azul"; // valor por defecto
    }

    // Constructor sobrecargado (con argumento de radio)
    public Circulo(double radio) {
        this.radio = radio;
        this.color = "azul"; // color por defecto
    }

    // c. Métodos públicos
    public double getRadio() {
        return radio;
    }

    public double getArea() {
        return radio * radio * Math.PI; // Fórmula: area = radio^2 * PI
    }
 // Setter para el radio
    public void setRadio(double radio) {
        if (radio > 0) {       // validación opcional
            this.radio = radio;
        } else {
            System.out.println("El radio debe ser mayor que 0");
        }
    }

    // Setter para el color
    public void setColor(String color) {
        if (color != null && !color.isEmpty()) {
            this.color = color;
        } else {
            System.out.println("Color inválido");
        }
    }
}
