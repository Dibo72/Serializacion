import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class leerArchivo {
    public void leerBinario() {
        try(ObjectInputStream lector = new ObjectInputStream(new FileInputStream("Libros.ser"))) {

            while (true) {
                Libro seguridad = (Libro) lector.readObject();
                System.out.println(seguridad);
            }
        }catch (EOFException p){

        }catch (IOException | ClassNotFoundException e){
            System.out.println("No se puede leer el archivo " + e.getMessage());
        }
    }
}
