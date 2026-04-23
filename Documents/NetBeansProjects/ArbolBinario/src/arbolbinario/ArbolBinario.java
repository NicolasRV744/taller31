package arbolbinario;
import java.util.Scanner;

public class ArbolBinario {

    // 🌳 Nodo (clase interna)
    static class Nodo {
        int valor;
        Nodo izquierdo, derecho;

        public Nodo(int valor) {
            this.valor = valor;
            izquierdo = derecho = null;
        }
    }

    // 🌳 Raíz del árbol
    static Nodo raiz = null;

    // 🔹 Insertar
    public static Nodo insertar(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }

        if (valor < nodo.valor) {
            nodo.izquierdo = insertar(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = insertar(nodo.derecho, valor);
        }

        return nodo;
    }

    // 🔹 Buscar
    public static boolean buscar(Nodo nodo, int valor) {
        if (nodo == null) return false;

        if (valor == nodo.valor) return true;

        if (valor < nodo.valor) {
            return buscar(nodo.izquierdo, valor);
        } else {
            return buscar(nodo.derecho, valor);
        }
    }

    // 🔹 Recorridos
    public static void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inorden(nodo.derecho);
        }
    }

    public static void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preorden(nodo.izquierdo);
            preorden(nodo.derecho);
        }
    }

    public static void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.izquierdo);
            postorden(nodo.derecho);
            System.out.print(nodo.valor + " ");
        }
    }

    // 🔹 Contar nodos
    public static int contar(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contar(nodo.izquierdo) + contar(nodo.derecho);
    }

    // 🔹 Altura
    public static int altura(Nodo nodo) {
        if (nodo == null) return -1;

        int izq = altura(nodo.izquierdo);
        int der = altura(nodo.derecho);

        return 1 + Math.max(izq, der);
    }

    // 🔹 Mínimo
    public static int minimo(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo.valor;
    }

    // 🔹 Máximo
    public static int maximo(Nodo nodo) {
        while (nodo.derecho != null) {
            nodo = nodo.derecho;
        }
        return nodo.valor;
    }

    // 🚀 MAIN con menú
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion, valor;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertar");
            System.out.println("2. Buscar");
            System.out.println("3. Inorden");
            System.out.println("4. Preorden");
            System.out.println("5. Postorden");
            System.out.println("6. Contar nodos");
            System.out.println("7. Altura");
            System.out.println("8. Min y Max");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Valor: ");
                    valor = sc.nextInt();
                    raiz = insertar(raiz, valor);
                    break;

                case 2:
                    System.out.print("Valor a buscar: ");
                    valor = sc.nextInt();
                    System.out.println(buscar(raiz, valor) ? "Encontrado" : "No encontrado");
                    break;

                case 3:
                    inorden(raiz);
                    break;

                case 4:
                    preorden(raiz);
                    break;

                case 5:
                    postorden(raiz);
                    break;

                case 6:
                    System.out.println("Total nodos: " + contar(raiz));
                    break;

                case 7:
                    System.out.println("Altura: " + altura(raiz));
                    break;

                case 8:
                    if (raiz != null) {
                        System.out.println("Min: " + minimo(raiz));
                        System.out.println("Max: " + maximo(raiz));
                    } else {
                        System.out.println("Arbol vacio");
                    }
                    break;
            }

        } while (opcion != 0);
    }
}