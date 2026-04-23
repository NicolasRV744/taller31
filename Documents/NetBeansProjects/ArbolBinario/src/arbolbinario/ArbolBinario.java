package arbolbinario;
import java.util.Scanner;

public class ArbolBinario {

    // 🌳 Nodo (Producto)
    static class Nodo {
        int codigo;
        String nombre;
        double precio;
        Nodo izquierdo, derecho;

        public Nodo(int codigo, String nombre, double precio) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            izquierdo = derecho = null;
        }
    }

    // 🌳 Raíz
    static Nodo raiz = null;

    // 🔹 Insertar producto
    public static Nodo insertar(Nodo nodo, int codigo, String nombre, double precio) {
        if (nodo == null) {
            return new Nodo(codigo, nombre, precio);
        }

        if (codigo < nodo.codigo) {
            nodo.izquierdo = insertar(nodo.izquierdo, codigo, nombre, precio);
        } else if (codigo > nodo.codigo) {
            nodo.derecho = insertar(nodo.derecho, codigo, nombre, precio);
        }

        return nodo;
    }

    // 🔹 Buscar producto
    public static Nodo buscar(Nodo nodo, int codigo) {
        if (nodo == null) return null;

        if (codigo == nodo.codigo) return nodo;

        if (codigo < nodo.codigo) {
            return buscar(nodo.izquierdo, codigo);
        } else {
            return buscar(nodo.derecho, codigo);
        }
    }

    // 🔹 Mostrar productos ordenados
    public static void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.println("Codigo: " + nodo.codigo +
                               " | Nombre: " + nodo.nombre +
                               " | Precio: $" + nodo.precio);
            inorden(nodo.derecho);
        }
    }

    // 🔹 Contar productos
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

    // 🔹 Producto con código mínimo
    public static Nodo minimo(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    // 🔹 Producto con código máximo
    public static Nodo maximo(Nodo nodo) {
        while (nodo.derecho != null) {
            nodo = nodo.derecho;
        }
        return nodo;
    }

    // 🚀 MAIN
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion, codigo;
        String nombre;
        double precio;

        do {
            System.out.println("\n--- INVENTARIO ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Mostrar productos");
            System.out.println("4. Total productos");
            System.out.println("5. Altura del arbol");
            System.out.println("6. Producto con codigo min y max");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Codigo: ");
                    codigo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    nombre = sc.nextLine();

                    System.out.print("Precio: ");
                    precio = sc.nextDouble();

                    raiz = insertar(raiz, codigo, nombre, precio);
                    break;

                case 2:
                    System.out.print("Codigo a buscar: ");
                    codigo = sc.nextInt();

                    Nodo encontrado = buscar(raiz, codigo);

                    if (encontrado != null) {
                        System.out.println("Producto: " + encontrado.nombre +
                                           " | Precio: $" + encontrado.precio);
                    } else {
                        System.out.println("No existe");
                    }
                    break;

                case 3:
                    inorden(raiz);
                    break;

                case 4:
                    System.out.println("Total: " + contar(raiz));
                    break;

                case 5:
                    System.out.println("Altura: " + altura(raiz));
                    break;

                case 6:
                    if (raiz != null) {
                        Nodo min = minimo(raiz);
                        Nodo max = maximo(raiz);

                        System.out.println("Min: " + min.codigo + " (" + min.nombre + ")");
                        System.out.println("Max: " + max.codigo + " (" + max.nombre + ")");
                    } else {
                        System.out.println("Inventario vacio");
                    }
                    break;
            }

        } while (opcion != 0);
    }
}