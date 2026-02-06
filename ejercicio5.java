import java.util.InputMismatchException;
import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continuar;

        do {
            int nota = -1;   Valor por defecto inválido

            try {
                System.out.print(Ingresa la nota (0-100) );
                nota = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println(Error Debes ingresar un número entero.);
                scanner.nextLine();  Limpia el buffer
            }

             Validación de rango solo si se recibió un número válido
            if (nota = 0 && nota = 100) {
                char letra;

                 Determinar la letra con ifelse
                if (nota = 90) {
                    letra = 'A';
                } else if (nota = 80) {
                    letra = 'B';
                } else if (nota = 70) {
                    letra = 'C';
                } else if (nota = 60) {
                    letra = 'D';
                } else {
                    letra = 'F';
                }

                System.out.println(Calificación obtenida  + letra);
                 Mensaje según la letra usando switch
                switch (letra) {
                    case 'A'
                        System.out.println(Excelente trabajo);
                        break;
                    case 'B'
                        System.out.println(Buen trabajo);
                        break;
                    case 'C'
                        System.out.println(Puedes mejorar);
                        break;
                    case 'D'
                        System.out.println(Estudia un poco más);
                        break;
                    case 'F'
                        System.out.println(Debes esforzarte más);
                        break;
                }
            } else {
                 Mensaje de rango inválido
                if (nota != -1) {
                    System.out.println(Error La nota debe estar entre 0 y 100.);
                }
            }
            System.out.print(n¿Deseas ingresar otra nota (SN) );
            continuar = scanner.next();
            scanner.nextLine();  Evita problemas con el buffer

        } while (continuar.equalsIgnoreCase(S));

        scanner.close();
        System.out.println(Programa finalizado.);
    }
}

