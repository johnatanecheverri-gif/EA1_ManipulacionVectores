import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OperacionesVector gestor = new OperacionesVector();
        
        int opcion = 0;

        System.out.println("==================================================");
        System.out.println("  SISTEMA DE MANIPULACIÓN DE VECTORES EN JAVA (EA1)");
        System.out.println("==================================================");

        // Paso inicial obligatorio
        gestor.llenarVector(scanner);

        do {
            System.out.println("\n----------------- MENÚ DE OPCIONES -----------------");
            System.out.println("1. Mostrar vector completo");
            System.out.println("2. Buscar un número en el vector");
            System.out.println("3. Ver el número MAYOR y MENOR");
            System.out.println("4. Identificar múltiplos de un número X");
            System.out.println("5. Ver suma total de los valores");
            System.out.println("6. Generar nuevo vector con valores sobre el promedio");
            System.out.println("7. Reemplazar y volver a llenar el vector");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();

                switch (opcion) {
                    case 1:
                        gestor.mostrarVector();
                        break;
                    case 2:
                        System.out.print("Ingrese el número que desea buscar: ");
                        int numBuscar = pedirEnteroValido(scanner);
                        gestor.buscarNumero(numBuscar);
                        break;
                    case 3:
                        gestor.determinarMayorMenor();
                        break;
                    case 4:
                        System.out.print("Ingrese el valor de X para hallar múltiplos: ");
                        int x = pedirEnteroValido(scanner);
                        gestor.identificarMultiplos(x);
                        break;
                    case 5:
                        System.out.println("\nSuma total de los elementos: " + gestor.calcularSumaTotal());
                        break;
                    case 6:
                        gestor.crearVectorSobrePromedio();
                        break;
                    case 7:
                        gestor.llenarVector(scanner);
                        break;
                    case 8:
                        System.out.println("Finalizando programa. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Seleccione entre 1 y 8.");
                }
            } else {
                System.out.println("Error: Por favor ingrese un número de opción válido.");
                scanner.next();
            }

        } while (opcion != 8);

        scanner.close();
    }

    private static int pedirEnteroValido(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Ingrese un entero:");
            scanner.next();
        }
        return scanner.nextInt();
    }
}