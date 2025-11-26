import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args) {

    String nombreProducto = "";
    double precioProducto = 0;
    int cantidadComprar = 0;
    final double impuesto = 0.21;
    double dineroCliente = 0;

    Scanner datosCliente = new Scanner(System.in);

        System.out.println("Dime el nombre de tu producto: ");
        nombreProducto = datosCliente.nextLine();

        System.out.println("Dame el precio: ");
        precioProducto = datosCliente.nextDouble();

        System.out.println("dame la cantidad que vas a comprar: ");
        cantidadComprar = datosCliente.nextInt();

        System.out.println("Dime tu presupuesto: ");
        dineroCliente = datosCliente.nextDouble();

        datosCliente.nextLine(); // limpia el ENTER sobrante y no se salta el sigueinte nextLine

        double subTotal = (precioProducto * cantidadComprar);
        double totalAPagar = subTotal + (subTotal * impuesto);
        int totalRedondeado = ((int) totalAPagar);

        boolean puedeComprar = dineroCliente >= totalAPagar;

        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio del  producto: " + precioProducto);
        System.out.println("La cantidad que vas a comprar: " + cantidadComprar);
        System.out.println("Tu presupuesto: " + dineroCliente);
        System.out.println("Subtotal: " + subTotal);
        System.out.println("Total con impuestos: " + totalAPagar);
        System.out.println("Totsl con promocion: " + totalRedondeado);
        System.out.println("¿Compra aprobada?: " + puedeComprar);


    }
}