public class BusquedaLineal {

    public static void main(String[] args) {
        int[] arreglo = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int valorABuscar = 7;
        int comparacionesRealizadas = busquedalineal(arreglo, valorABuscar);

        System.out.println("Buscando el número: " + valorABuscar);
        System.out.println("El número de comparaciones fue: " + comparacionesRealizadas);
        valorABuscar = 1;
        System.out.println("\nBuscando el número: " + valorABuscar);
        System.out.println("El número de comparaciones fue: " + busquedalineal(arreglo, valorABuscar));
        valorABuscar = 10;
        System.out.println("\nBuscando el número: " + valorABuscar);
        System.out.println("El número de comparaciones fue: " + busquedalineal(arreglo, valorABuscar));
        valorABuscar = 15;
        System.out.println("\nBuscando el número: " + valorABuscar);
        System.out.println("El número de comparaciones fue: " + busquedalineal(arreglo, valorABuscar));
    }

    public static int busquedalineal(int[] arreglo, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            if (arreglo[i] == valor) {
                return comparaciones;
            }
        }
        return comparaciones;
    }
}