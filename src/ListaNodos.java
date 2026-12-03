// Lista enlazada propia para guardar los hijos de un nodo
public class ListaNodos {

    // Cada elemento guarda un nodo y apunta al siguiente de la lista
    private class Elemento {
        Nodo dato;
        Elemento siguiente;

        Elemento(Nodo dato) {
            this.dato = dato;
        }
    }

    private Elemento primero;  // inicio de la lista
    private int cantidad;      // cuantos nodos hay guardados

    public ListaNodos() {
        primero = null;
        cantidad = 0;
    }

    // Agrega al final para respetar el orden en que se insertan
    public void agregar(Nodo nodo) {
        Elemento nuevo = new Elemento(nodo);
        if (primero == null) {
            primero = nuevo;
        } else {
            // Recorre hasta el ultimo y lo engancha ahí
            Elemento actual = primero;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        cantidad++;
    }

    // Regresa el nodo de la posición i (empieza en 0), o null si no existe
    public Nodo obtener(int i) {
        if (i < 0 || i >= cantidad) {
            return null;
        }
        Elemento actual = primero;
        for (int k = 0; k < i; k++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public int tamano() {
        return cantidad;
    }
}
