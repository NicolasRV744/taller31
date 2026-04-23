
package arbolbinario;
import java.util.Scanner;


public class ArbolBinario {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArbolBinario arbol = new ArbolBinario();

        int opcion, valor;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertar");
            System.out.println("2. Buscar");
            System.out.println("3. Recorrido Inorden");
            System.out.println("4. Recorrido Preorden");
            System.out.println("5. Recorrido Postorden");
            System.out.println("6. Contar nodos");
            System.out.println("7. Altura");
            System.out.println("8. Minimo y Maximo");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Valor: ");
                    valor = sc.nextInt();
                    arbol.raiz = arbol.insertar(arbol.raiz, valor);
                    break;

                case 2:
                    System.out.print("Valor a buscar: ");
                    valor = sc.nextInt();
                    System.out.println(arbol.buscar(arbol.raiz, valor) ? "Encontrado" : "No encontrado");
                    break;

                case 3:
                    arbol.inorden(arbol.raiz);
                    break;

                case 4:
                    arbol.preorden(arbol.raiz);
                    break;

                case 5:
                    arbol.postorden(arbol.raiz);
                    break;

                case 6:
                    System.out.println("Total nodos: " + arbol.contar(arbol.raiz));
                    break;

                case 7:
                    System.out.println("Altura: " + arbol.altura(arbol.raiz));
                    break;

                case 8:
                    if (arbol.raiz != null) {
                        System.out.println("Min: " + arbol.minimo(arbol.raiz));
                        System.out.println("Max: " + arbol.maximo(arbol.raiz));
                    }
                    break;
            }

        } while (opcion != 0);
    }
}
        
  
    }
    
}
