import java.util.Scanner;

public class agendadecontactos {

    static class Contacto {
        String nombre, telefono, correo;
        Contacto siguiente, anterior;

        Contacto(String n, String t, String c) {
            nombre = n; telefono = t; correo = c;
        }
    }

    static class Agenda {
        Contacto gordas, alexander;

        void agregar(String n, String t, String c) {
            Contacto nuevo = new Contacto(n, t, c);
            if (gordas == null) gordas = alexander = nuevo;
            else {
                alexander.siguiente = nuevo;
                nuevo.anterior = alexander;
                alexander = nuevo;
            }
        }

        void buscar(String n) {
            Contacto c = gordas;
            while (c != null) {
                if (c.nombre.equalsIgnoreCase(n)) {
                    mostrar(c);
                    return;
                }
                c = c.siguiente;
            }
            System.out.println("No encontrado.");
        }

        void eliminar(String n) {
            Contacto c = gordas;
            while (c != null) {
                if (c.nombre.equalsIgnoreCase(n)) {
                    if (c.anterior != null) c.anterior.siguiente = c.siguiente;
                    else gordas = c.siguiente;
                    if (c.siguiente != null) c.siguiente.anterior = c.anterior;
                    else alexander = c.anterior;
                    System.out.println("Eliminado.");
                    return;
                }
                c = c.siguiente;
            }
            System.out.println("No encontrado.");
        }

        void mostrarTodos() {
            Contacto c = gordas;
            while (c != null) {
                mostrar(c);
                c = c.siguiente;
            }
        }

        void mostrar(Contacto c) {
            System.out.println(c.nombre + " - " + c.telefono + " - " + c.correo);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int op;

        do {
            System.out.println("\n1. Agregar  2. Buscar  3. Eliminar  4. Mostrar  5. Salir");
            System.out.print("Opción: ");
            op = sc.nextInt(); sc.nextLine();

            if (op == 1) {
                System.out.print("Nombre: "); String n = sc.nextLine();
                System.out.print("Teléfono: "); String t = sc.nextLine();
                System.out.print("Correo: "); String c = sc.nextLine();
                agenda.agregar(n, t, c);
            } else if (op == 2) {
                System.out.print("Nombre a buscar: ");
                agenda.buscar(sc.nextLine());
            } else if (op == 3) {
                System.out.print("Nombre a eliminar: ");
                agenda.eliminar(sc.nextLine());
            } else if (op == 4) {
                agenda.mostrarTodos();
            }

        } while (op != 5);
    }
}