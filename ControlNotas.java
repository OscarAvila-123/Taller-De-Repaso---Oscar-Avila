import java.util.Scanner;

public class ControlNotas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int cantidadNotas;
        double nota;
        double suma = 0;

        System.out.print("¿Cuántas notas desea registrar? ");
        cantidadNotas = scanner.nextInt();

        for (int i = 1; i <= cantidadNotas; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = scanner.nextDouble();
            suma += nota;
        }

        double promedio = suma / cantidadNotas;

        System.out.println("Promedio: " + promedio);

        if (promedio >= 3.0) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

        scanner.close();
    }
}