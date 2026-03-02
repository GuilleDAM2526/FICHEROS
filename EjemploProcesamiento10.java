import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 * Cambia los tabuladores por 2 espacios
 * 
 * @author profe
 */
public class EjemploProcesamiento10 {
    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            System.out.print("Procesando el archivo " + args[i] + "...");
            try {
                // renombra el fichero añadiendo ".tmp"
                File ficheroOriginal = new File(args[i]);
                File ficheroTemporal = new File(args[i] + ".tmp"); // ".temp":aqui creamos un archivo temporal
                ficheroOriginal.renameTo(ficheroTemporal);// copio el fichero de un lado a otro
                // lee los datos del archivo temporal
                BufferedReader bufferLector = new BufferedReader(new FileReader(args[i] + ".tmp"));
                // crea un fichero nuevo con el nombre original
                BufferedWriter bufferEscriba = new BufferedWriter(new FileWriter(args[i]));
                String linea = "";
                while (linea != null) {
                    linea = bufferLector.readLine();
                    if (linea != null) {
                        // cambia el tabulador por 2 espacios
                        linea = linea.replace("    ", "  ");
                        bufferEscriba.write(linea + "\n");
                    }
                }
                bufferLector.close();
                bufferEscriba.close();
                //ficheroTemporal.delete();// borra el fichero temporal
            } catch (IOException ioe) {
                System.out.println("Se ha producido un error de lectura/escritura");
                System.err.println(ioe.getMessage());
            }
            System.out.println("hecho");
        }
    }
}