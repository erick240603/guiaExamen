package guiaexamen;

import java.nio.file.*;
import java.io.*;
import java.util.*;

public class gestorCSV {

    private static final String RH = "datos_app";
    private static final String ARCHIVO = RH + "/trabajadores.csv";

    public static void prepararEntorno() {
        Path pathDirectorio = Paths.get(RH);
        try {
            if (Files.notExists(pathDirectorio)) {
                Files.createDirectories(pathDirectorio);
                System.out.println(" Self-Healing: Directorio '" + RH + "' creado en la raíz.");
            }
        } catch (IOException e) {
            System.err.println(" Error preparando la infraestructura: " + e.getMessage());
        }
    }

    public static void exportarDatosNIO(List<String> lineasCsv) {
        Path pathArchivo = Paths.get(ARCHIVO);
        try {

            Files.write(pathArchivo, lineasCsv,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );
            System.out.println("Exportación NIO: Archivo guardado correctamente.");
        } catch (IOException e) {
            System.err.println(" Error escribiendo el archivo: " + e.getMessage());
        }
    }

    public static void importarDatosIO() {
        System.out.println(" Iniciando lectura  (IO):");

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] columnas = linea.split(",");
                System.out.println(" Trabajador: " + columnas[0] + " | Evaluacion: " + columnas[1]);
            }
        } catch (FileNotFoundException e) {
            System.err.println(" El archivo no existe.");
        } catch (IOException e) {
            System.err.println(" Error leyendo el archivo: " + e.getMessage());
        }
    }
}
