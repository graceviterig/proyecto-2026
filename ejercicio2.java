
import java.util.Scanner;

public class ejercicio2 {
    public static void main (String[] args) throws Exception {
        double venta=0, descuento=0, ventat=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el monto de la venta: ");
        venta = sc.nextDouble();
        if (venta>100) {
            descuento = venta*0.20;
            ventat = venta-descuento;
            System.out.println("Cliente con descuento de "+descuento + " su valor total a pagar es: "+ ventat);
        } else {
            System.out.println("Cliente sin descuento");
        }
    }
}
