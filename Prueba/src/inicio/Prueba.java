package inicio;

import java.util.Scanner;

public class Prueba {

    public static void main(String[] args) {
        System.out.println("Hola Mundo desde Java!");

        // menu de opciones - tarea para la clase 5

/*
mostrar un menu con las siguientes opciones
1 - ingrese articulo
2 - consulte articulos
3 - modifique articulo
4 - elimine articulo
5 - salir del menu opciones

mostrar el menu mientras la opcion sea distinta a la 5
cada vez que el usuario elija una opcion diferente a la 5, mostraremos para el resto de opciones 
un mensaje con lo que el usuario eligió.
para mostrar el menu usamos do while
para validar las opciones usamos condicional múltiple.

*/

        Scanner scanner = new Scanner(System.in);
        int opcion;
        do {

            System.out.println("\nMENU DE OPCIONES\n");
            System.out.println("1 - Ingresar Artículo");
            System.out.println("2 - Consultar Artículos");
            System.out.println("3 - Modificar Artículo");
            System.out.println("4 - Eliminar Artículo");
            System.out.println("5 - Salir del menú");

            System.out.print("\n1Ingrese Opción del Menú: ");
            opcion = scanner.nextInt();
            switch(opcion){
            case 1:
               System.out.println("\nseleccinó opcion 1.");
               break;
            case 2: 
                System.out.println("\nseleccinó opcion 2.");
                break;
            case 3:
                System.out.println("\nseleccinó opcion 3.");
                break;
            case 4:
                System.out.println("\nseleccinó opcion 4.");
                break;
            case 5:
                System.out.println("\nseleccinó opcion 5.");
                break;
            default:
                System.out.println("\nOpción no válida. Ingrese nuevamente.");

            }
        } while (opcion !=5);


        scanner.close();
    }

}