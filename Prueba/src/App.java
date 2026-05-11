import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int stockCafePremium = 150;
        System.out.println("Stock actual de Café Premium: " +
        stockCafePremium);

        Scanner sc = new Scanner(System.in);
        System.out.println("Por favor, ingresa tu nombre: ");
        String nombreCliente = sc.nextLine();
        System.out.println("Bienvenida a nuestra Tienda, " + nombreCliente + "!");


        int demanda = 120;
        if (stockCafePremium >= demanda) {
                System.out.println("Podemos cubrir el pedido de " + demanda + " Juanunidades.");
        } else {
            System.out.println("No hay stock suficiente para cubrir el pedido.");
            
        }

        int precioUnitario = 200;
        int cantidad = 10;
        int costoTotal = precioUnitario * cantidad; // 2000
        System.out.println("El costo total del pedido es: $" + costoTotal);

        if (costoTotal > 1000) {

            System.out.println("Aplica un descuento especial");
        } else {
            System.out.println("No alcanzó el descuento especial.");
        }

            //.equalsIgnoreCase

            


    }
}
