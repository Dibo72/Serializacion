import java.util.ArrayList;
public class Serializacion {
    public static void main(String[] args) {
        ArrayList<Libro> lista = new ArrayList<Libro>();
        añadirLista add = new añadirLista();
        add.addLibro(lista);

        guardarArchivo guardar = new guardarArchivo();
        guardar.guardarBinario(lista);
        System.out.println("Lista de libros guardados");

        System.out.println("Leyendo lista de libros...");

        leerArchivo leer = new leerArchivo();
        leer.leerBinario();
    }
}