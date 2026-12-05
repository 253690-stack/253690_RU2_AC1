import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Creacion del arreglo de 20 enteros
        int listaOriginal[] = new int[20];
        boolean generado = false;
        boolean ordenado = false;
        int opcion = 0;

        do {
            System.out.println("\n Práctica: Búsqueda Binaria");
            System.out.println("1. Generar 20 números aleatorios");
            System.out.println("2. Ordenar arreglo");
            System.out.println("3. Buscar un número");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1:
                    OperacionesArreglo.generarNumeros(listaOriginal);
                    generado = true;
                    ordenado = false; // Si se regenera, vuelve a estar desordenado
                    break;

                case 2:
                    if (!generado) {
                        System.out.println("Primero debe generar los números.");
                    } else {
                        System.out.println("\nProceso de QuickSort");
                        OperacionesArreglo.ordenarQuicksort(listaOriginal, 0, listaOriginal.length - 1);
                        ordenado = true;
                        System.out.println("\nLista ordenada de menor a mayor:");
                        OperacionesArreglo.mostrarArreglo(listaOriginal);
                    }
                    break;

                case 3:
                    if (!ordenado) {
                        System.out.println("El arreglo debe estar generado y/u ordenado antes de usar Búsqueda Binaria.");
                    } else {
                        System.out.print("Ingrese el número que desea buscar: ");
                        int valorBuscado;
                        try {
                            valorBuscado = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Ingrese un número entero válido.");
                            break;
                        }

                        int posicion = OperacionesArreglo.buscar(listaOriginal, valorBuscado, 0, listaOriginal.length - 1);

                        if (posicion == -1) {
                            System.out.println("El número " + valorBuscado + " no se encuentra en el arreglo.");
                        } else {
                            // Indica la mitad del arreglo
                            int mitad = listaOriginal.length / 2;
                            String lado = (posicion < mitad) ? "lado izquierdo" : "lado derecho";
                            System.out.println("Ta aquí, El número " + valorBuscado + " está en el índice [" 
                                    + posicion + "] (" + lado + " del arreglo).");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}