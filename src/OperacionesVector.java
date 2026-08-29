import java.util.Scanner;

public class OperacionesVector {

    private int[] datos;
    private final int TAMANO = 15;
    private final int RANGO_MIN = 10;
    private final int RANGO_MAX = 100;

    public OperacionesVector() {
        this.datos = new int[TAMANO];
    }

    // 1. Llenar vector con validación de rango (10 - 100)
    public void llenarVector(Scanner scanner) {
        System.out.println("=== LLENADO DEL VECTOR (15 elementos entre 10 y 100) ===");
        for (int i = 0; i < TAMANO; i++) {
            int valor = 0;
            boolean entradaValida = false;

            while (!entradaValida) {
                System.out.print("Ingrese número para la posición [" + i + "]: ");
                
                if (scanner.hasNextInt()) {
                    valor = scanner.nextInt();
                    if (valor >= RANGO_MIN && valor <= RANGO_MAX) {
                        entradaValida = true;
                    } else {
                        System.out.println("  [ERROR] El número está fuera del rango permitido (10 a 100). Reintente.");
                    }
                } else {
                    System.out.println("  [ERROR] Entrada no válida. Debe ingresar un número entero.");
                    scanner.next();
                }
            }
            datos[i] = valor;
        }
        System.out.println("\n¡Vector completado con éxito!");
        mostrarVector();
    }

    // Muestra el contenido actual del vector
    public void mostrarVector() {
        System.out.print("VECTOR ACTUAL: [ ");
        for (int i = 0; i < datos.length; i++) {
            System.out.print(datos[i] + (i < datos.length - 1 ? ", " : " "));
        }
        System.out.println("]");
    }

    // 2. Buscar únicamente un valor en el vector
    public void buscarNumero(int valorBuscado) {
        boolean encontrado = false;
        int posicion = -1;

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == valorBuscado) {
                encontrado = true;
                posicion = i;
                break;
            }
        }

        System.out.println("\n--- BÚSQUEDA DE VALOR ---");
        if (encontrado) {
            System.out.println("-> El número " + valorBuscado + " fue ENCONTRADO en la posición (índice): [" + posicion + "]");
        } else {
            System.out.println("-> El número " + valorBuscado + " NO se encuentra en el vector.");
        }
    }

    // 3. Determinar el mayor y el menor número dentro del vector
    public void determinarMayorMenor() {
        int mayor = datos[0];
        int menor = datos[0];

        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > mayor) {
                mayor = datos[i];
            }
            if (datos[i] < menor) {
                menor = datos[i];
            }
        }

        System.out.println("\n--- ANÁLISIS DE EXTREMOS ---");
        System.out.println("-> Valor MAYOR dentro del vector: " + mayor);
        System.out.println("-> Valor MENOR dentro del vector: " + menor);
    }

    // 4. Identificar múltiplos de X
    public void identificarMultiplos(int x) {
        if (x == 0) {
            System.out.println("No se pueden calcular múltiplos de cero.");
            return;
        }

        boolean existeMultiplo = false;
        System.out.println("\n--- MÚLTIPLOS DE " + x + " ---");
        System.out.print("Elementos múltiplos de " + x + ": [ ");

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] % x == 0) {
                System.out.print(datos[i] + " ");
                existeMultiplo = true;
            }
        }
        System.out.println("]");

        if (!existeMultiplo) {
            System.out.println("No hay múltiplos de " + x + " en el vector.");
        }
    }

    // 5. Calcular la suma de todos los valores
    public int calcularSumaTotal() {
        int suma = 0;
        for (int num : datos) {
            suma += num;
        }
        return suma;
    }

    // 6. Crear un nuevo vector con elementos por encima del promedio
    public void crearVectorSobrePromedio() {
        int suma = calcularSumaTotal();
        double promedio = (double) suma / datos.length;

        System.out.println("\n--- ANÁLISIS SOBRE EL PROMEDIO ---");
        System.out.printf("Promedio general del vector: %.2f\n", promedio);

        int contadorSobrePromedio = 0;
        for (int num : datos) {
            if (num > promedio) {
                contadorSobrePromedio++;
            }
        }

        if (contadorSobrePromedio == 0) {
            System.out.println("No existen números mayores al promedio en este vector.");
            return;
        }

        int[] vectorSobrePromedio = new int[contadorSobrePromedio];
        int indiceNuevo = 0;

        for (int num : datos) {
            if (num > promedio) {
                vectorSobrePromedio[indiceNuevo] = num;
                indiceNuevo++;
            }
        }

        System.out.println("Cantidad de números por encima del promedio: " + contadorSobrePromedio);
        System.out.print("NUEVO VECTOR (mayores al promedio): [ ");
        for (int i = 0; i < vectorSobrePromedio.length; i++) {
            System.out.print(vectorSobrePromedio[i] + (i < vectorSobrePromedio.length - 1 ? ", " : " "));
        }
        System.out.println("]");
    }
}