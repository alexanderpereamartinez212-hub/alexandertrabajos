public class matrices {

    // Nodo para lista simple con valor entero
    static class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int v) {
            valor = v;
            siguiente = null;
        }
    }

    // Lista simplemente enlazada
    static class Lista {
        Nodo inicio;

        // Agrega nodo al final
        void agregar(int valor) {
            Nodo nuevo = new Nodo(valor);
            if (inicio == null) {
                inicio = nuevo;
            } else {
                Nodo aux = inicio;
                while (aux.siguiente != null) {
                    aux = aux.siguiente;
                }
                aux.siguiente = nuevo;
            }
        }

        // Muestra todos los valores de la lista
        void mostrar() {
            Nodo aux = inicio;
            System.out.print("Valores en la diagonal principal: ");
            while (aux != null) {
                System.out.print(aux.valor + " ");
                aux = aux.siguiente;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matriz = new int[3][3];

        // Rellenar la matriz con algunos valores, aquí de ejemplo fijo
        int contador = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = contador++;
            }
        }

        // Mostrar matriz
        System.out.println("Matriz 3x3:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        // Crear lista y almacenar diagonal principal
        Lista lista = new Lista();
        for (int i = 0; i < 3; i++) {
            lista.agregar(matriz[i][i]);
        }

        // Mostrar lista con valores de diagonal principal
        lista.mostrar();
    }
}
