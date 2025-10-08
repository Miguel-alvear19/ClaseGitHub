import java.util.Scanner;

public class TiendaRopa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        double valorPrenda = 0;
        int cantidad = 0;
        double subtotal = 0, descuento = 0, totalDescuento = 0, iva = 0, total = 0;

        do {
            System.out.println("///// MENÚ DE COMPRAS /////");
            System.out.println("1. Camisetas - Valor: $25.000");
            System.out.println("2. Pantalones - Valor: $45.000");
            System.out.println("3. Chaquetas - Valor: $65.000");
            System.out.println("4. Salir");
            System.out.print("Digite su opción: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                System.out.print("Ingrese la cantidad de prendas: ");
                cantidad = sc.nextInt();

                switch (opcion) {
                    case 1:
                        valorPrenda = 25000;
                        break;
                    case 2:
                        valorPrenda = 45000;
                        break;
                    case 3:
                        valorPrenda = 65000;
                        break;
                }

                subtotal = valorPrenda * cantidad;

                if (cantidad >= 3 && cantidad <= 4) {
                    descuento = 0.10;
                } else if (cantidad > 4) {
                    descuento = 0.15;
                } else {
                    descuento = 0.0;
                }

                totalDescuento = subtotal - (subtotal * descuento);

                iva = totalDescuento * 0.19;

                total = totalDescuento + iva;

                System.out.println("\n///// FACTURA /////");
                System.out.println("Valor unitario: $" + valorPrenda);
                System.out.println("Cantidad: " + cantidad);
                System.out.println("Subtotal: $" + subtotal);
                System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
                System.out.println("Subtotal con descuento: $" + totalDescuento);
                System.out.println("IVA (19%): $" + iva);
                System.out.println("TOTAL A PAGAR: $" + total);
            }

        } while (opcion != 4);

        System.out.println("Gracias por su compra perra.");
        sc.close();
    }
}