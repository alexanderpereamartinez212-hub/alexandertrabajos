import java.util.Scanner;

public class agregar {

    // Nodo para lista simple
    static class Producto {
        int codigo;
        String nombre;
        int cantidad;
        Producto siguiente;

        Producto(int codigo, String nombre, int cantidad) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.cantidad = cantidad;
            this.siguiente = null;
        }
    }

    static class Inventario {
        Producto inicio;

        // Agregar producto al final de la lista
        void agregar(int codigo, String nombre, int cantidad) {
            Producto nuevo = new Producto(codigo, nombre, cantidad);
            if (inicio == null) {
                inicio = nuevo;
            } else {
                Producto aux = inicio;
                while (aux.siguiente != null) {
                    aux = aux.siguiente;
                }
                aux.siguiente = nuevo;
            }
            System.out.println("Producto agregado.");
        }

        // Buscar producto por código
        Producto buscar(int codigo) {
            Producto aux = inicio;
            while (aux != null) {
                if (aux.codigo == codigo) {
                    return aux;
                }
                aux = aux.siguiente;
            }
            return null; // no encontrado
        }

        // Mostrar todos los productos
        void mostrarTodos() {
            if (inicio == null) {
                System.out.println("Inventario vacío.");
                return;
            }
            Producto aux = inicio;
            while (aux != null) {
                System.out.println("Código: " + aux.codigo + ", Nombre: " + aux.nombre + ", Cantidad: " + aux.cantidad);
                aux = aux.siguiente;
            }
        }

        // Incrementar cantidad de un producto dado su código
        void incrementarCantidad(int codigo, int cantidad) {
            Producto p = buscar(codigo);
            if (p != null) {
                p.cantidad += cantidad;
                System.out.println("Cantidad incrementada. Nuevo total: " + p.cantidad);
            } else {
                System.out.println("Producto no encontrado.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();
        int opcion;

        do {
            System.out.println("\n--- Inventario de Productos ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Mostrar todos");
            System.out.println("4. Incrementar cantidad");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    inventario.agregar(codigo, nombre, cantidad);
                    break;

                case 2:
                    System.out.print("Código a buscar: ");
                    int codBuscar = sc.nextInt();
                    Producto encontrado = inventario.buscar(codBuscar);
                    if (encontrado != null) {
                        System.out.println("Producto encontrado:");
                        System.out.println("Código: " + encontrado.codigo + ", Nombre: " + encontrado.nombre + ", Cantidad: " + encontrado.cantidad);
                    } else {
                        System.out.println("Producto no encontrado.");
                    }
                    break;

                case 3:
                    inventario.mostrarTodos();
                    break;

                case 4:
                    System.out.print("Código del producto: ");
                    int codInc = sc.nextInt();
                    System.out.print("Cantidad a incrementar: ");
                    int inc = sc.nextInt();
                    inventario.incrementarCantidad(codInc, inc);
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
