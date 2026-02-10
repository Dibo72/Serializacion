import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class guardarArchivo {
    public void guardarBinario(ArrayList<Libro> lista) {
        try(ObjectOutputStream escribir = new ObjectOutputStream(new FileOutputStream("Libros.ser"))) {
            for (Libro libro : lista) {
                escribir.writeObject(libro);
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo" + e.getMessage());
        }
    }
}
