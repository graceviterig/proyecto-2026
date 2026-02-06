import java.util.Scanner;

public class ejercicio1 {
    public static void main (String[] args) throws Exception {
        // definición de variables
        int n1 = 5;
        char l1 = 'w';
        String c1;
        Double d1;

        // definicion de constantes
        final String palabra = "Clase 2025";

        // Solicitar datos
        Scanner datos = new Scanner(System.in);
        System.out.println("Ingrese un número: ");
        n1 = datos.nextInt();
        System.out.println("Ingrese una palabra: ");
        c1 = datos.next();
        System.out.println("Ingrese un número decimal: ");
        d1 = datos.nextDouble();
        System.out.println("Ingrese un caracter: ");
        l1 = datos.next().charAt(0);

        // Mostrar el contenido de las variables.
        System.out.println("El contenido de la variable n1 es: "+n1);
        System.out.println("El contenido de la variable c1 es: "+c1);
        System.out.println("El contenido de la variable d1 es: "+d1);
        System.out.println("El contenido de la variable l1 es: "+l1);

        datos.close();

    }
}
