import java.util.Scanner;

public class modulo {

    public static void main(String[] args) {
        
        int numero;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al sistema de verificación de números.");

        System.out.println("Escribe el número a verificar: ");

        numero = scanner.nextInt();
        numero = numero % 2;

        if (numero == 0) {

            System.out.println("Es un número par.");

        } else {
            System.out.println("Es un número impar.");
        }

        System.out.println("Reinicia el programa para volver a usar.");
    }
    
}
