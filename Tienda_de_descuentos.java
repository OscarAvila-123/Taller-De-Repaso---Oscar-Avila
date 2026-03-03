import java.util.Scanner;

public class Tienda_de_descuentos {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double IVA = 0.19;

        String Nombredelcliente;
        int cantidaddeproductos;
        double subtotal = 0;        
        double descuentototal = 0;  
        double totalapagar;

        System.out.println("Ingrese el nombre del cliente:");
        Nombredelcliente = scanner.nextLine();

        System.out.println("Cuantos productos va a comprar:");
        cantidaddeproductos = scanner.nextInt();

        for (int i = 1; i <= cantidaddeproductos; i++) {
            System.out.println("Ingrese el precio del producto " + i + ":");
            double precio = scanner.nextDouble();
            subtotal += precio;   
        }

        if (subtotal > 10000) {
            descuentototal = subtotal * 0.10;
        }

        double subtotalcondescuento = subtotal - descuentototal;
        totalapagar = subtotalcondescuento + (subtotalcondescuento * IVA);

        System.out.println("\n===== RESUMEN DE COMPRA =====");
        System.out.println("Cliente: " + Nombredelcliente);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuentototal);
        System.out.println("Total a pagar (con IVA): $" + totalapagar);

        scanner.close();
    }
}