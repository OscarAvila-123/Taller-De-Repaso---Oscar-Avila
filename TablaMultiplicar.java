import java.util.Scanner;

public class TablaMultiplicar {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número positivo: ");
        int numero = scanner.nextInt();

        if (numero > 0) {
            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }
        } else {
            System.out.println("Error: el número debe ser positivo.");
        }

        scanner.close();
    }
}