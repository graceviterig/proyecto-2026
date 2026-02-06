import java.util.Random;
import java.util.Scanner;

public class ejercicio4 {
    public static void main (String[] args) throws Exception {
        // Ejercicio que verifica si un número es primo o no de un número generado randómicamente.
        Random r = new Random();
        Scanner s = new Scanner(System.in);
        int num, opc, cont=0, x = 1;
        double res;
        num = r.nextInt(100);
        System.out.println("Digite opción del 1 al 3: ");
        opc = s.nextInt();

        switch (opc){
            case 1:
                for (int a=1; a<=num; a++) {
                    res=num%a;
                    if (res==0) {
                        cont ++;
                    }
                }
                break;
            case 2:
                while (x<=num) {
                    res = num%x;
                    if (res==0) {
                        cont ++;
                    }
                    x ++;
                }
                break;
            case 3:
                do {
                    res = num%x;
                    if (res==0) {
                        cont ++;
                    }
                    x ++;
                } while (x<=num);
                break;  
        }
        System.out.println("El número aleatorio es: "+num);
        if (cont==2) {
            System.out.println("El número "+num+" es primo");
        } else {
            System.out.println("El número "+num+" no es primo");
        }
    }
}
