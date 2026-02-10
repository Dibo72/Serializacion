import java.util.ArrayList;

public class añadirLista {
    public void addLibro(ArrayList<Libro> lista) {
        lista.add(new Libro("El principito", "Antoine de Saint-Exupéry", 1943));
        lista.add(new Libro("Harry Potter", "J.K. Rowlling", 1997));
        lista.add(new Libro("1948", "Yoram Kaniuk", 1949));
    }
}
