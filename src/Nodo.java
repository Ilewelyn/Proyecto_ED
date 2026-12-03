// representa un elemento del catalogo puede ser una categoria o un servicio/producto
public class Nodo {

    private String nombre;
    private Nodo padre;        // de quien cuelga este nodo y es null si es desde la raiz
    private ListaNodos hijos;  // los nodos que cuelgan de este

    // se rea el nodo sin padre y con la lista de hijos vacia
    public Nodo(String nombre) {
        this.nombre = nombre;
        this.padre = null;
        this.hijos = new ListaNodos();
    }

    // Agrega un hijo y le asigna este nodo como su padre
    public void agregarHijo(Nodo hijo) {
        hijo.padre = this;
        hijos.agregar(hijo);
    }

    // Es hoja si no tiene hijos
    public boolean esHoja() {
        return hijos.tamano() == 0;
    }

    // El grado es la cantidad de hijos directos
    public int grado() {
        return hijos.tamano();
    }

    // Para consultar los datos desde otras clases
    public String getNombre() { return nombre; }
    public Nodo getPadre() { return padre; }
    public ListaNodos getHijos() { return hijos; }
}