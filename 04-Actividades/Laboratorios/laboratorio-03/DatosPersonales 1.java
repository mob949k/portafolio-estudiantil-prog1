/* Integrantes: 
Alexander Garriga 8-1042-1256 
Melquiesedec Medina 8-1051-683 */

public class DatosPersonales {
    public static void main(String[] args) {

    String nombre = "Alexander";
    int edad = 19;
    double estatura = 182;
    boolean esInscrito = true;
    char inicial = 'A';
    final double pi = 3.1416;

    System.out.println("Nombre: " + nombre);
    System.out.println("Edad: " + edad);
    System.out.println("Estatura: " + estatura);
    System.out.println("Es inscrito: " + esInscrito);
    System.out.println("Inicial: " + inicial);
    System.out.println("Pi: " + pi);

    double num1 = 20;
    double num2 = 13;


    System.out.println("Número 1: " + num1);
    System.out.println("Número 2: " + num2);
    System.out.println("Suma: " + (num1 + num2));
    System.out.println("Resta: " + (num1 - num2));
    System.out.println("Multiplicación: " + (num1 * num2));
    System.out.println("División: " + (num1 / num2));
    System.out.println("Módulo: " + (num1 % num2));

    boolean resultado = num1 > num2;
    System.out.println(num1 + " > " + num2 + " Resultado: " + resultado);
    }
}


