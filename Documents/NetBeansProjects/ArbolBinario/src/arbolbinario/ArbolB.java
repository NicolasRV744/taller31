
package arbolbinario;

public class ArbolB {
    Nodo raiz;

    public ArbolBinario() {
        raiz = null;
    }

    // Insertar
    public Nodo insertar(Nodo nodo, int valor) {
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

    // Buscar
    public boolean buscar(Nodo nodo, int valor) {
        if (nodo == null) return false;

        if (valor == nodo.valor) return true;

        if (valor < nodo.valor) {
            return buscar(nodo.izquierdo, valor);
        } else {
            return buscar(nodo.derecho, valor);
        }
    }

    // Inorden
    public void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inorden(nodo.derecho);
        }
    }

    // Preorden
    public void preorden(Nodo nodo) {
        if (nodo != null) {
            System.out.print(nodo.valor + " ");
            preorden(nodo.izquierdo);
            preorden(nodo.derecho);
        }
    }

    // Postorden
    public void postorden(Nodo nodo) {
        if (nodo != null) {
            postorden(nodo.izquierdo);
            postorden(nodo.derecho);
            System.out.print(nodo.valor + " ");
        }
    }

    // Contar nodos
    public int contar(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + contar(nodo.izquierdo) + contar(nodo.derecho);
    }

    // Altura
    public int altura(Nodo nodo) {
        if (nodo == null) return -1;

        int izq = altura(nodo.izquierdo);
        int der = altura(nodo.derecho);

        return 1 + Math.max(izq, der);
    }

    // Mínimo
    public int minimo(Nodo nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo.valor;
    }

    // Máximo
    public int maximo(Nodo nodo) {
        while (nodo.derecho != null) {
            nodo = nodo.derecho;
        }
        return nodo.valor;
    }
}
    
}
