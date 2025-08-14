import java.util.Scanner;

public class calculadora{

    public static void main(String[] args) {
       
     Scanner escaner = new Scanner (System.in);

       System.out.println("Ingrese primer numero");
       int numero1 = escaner.nextInt();
       escaner.nextLine();
    
       System.out.println("Ingrese primer numero:");
       int numero2 = escaner.nextInt();
       escaner.nextLine();

       int suma, resta, multiplicacion, modulo, division;
       suma = numero1 + numero2;
       resta = numero1 - numero2;
       multiplicacion = numero1 * numero2;
       modulo = numero1 % numero2;
       division = numero1 / numero2;
       System.out.print("El resultado de la suma fue:" + suma);
       System.out.print("El resultado de la resta fue:" + resta);
       System.out.print("El resultado de la multiplicacion fue:" + multiplicacion);
       System.out.print("El resultado del modulo fue:" + modulo);
       System.out.print("El resultado de la division fue:" + division);
    }
// Declarar un metodo
public static double sumar(double a, double b) {
    return a + b;
   }
}

