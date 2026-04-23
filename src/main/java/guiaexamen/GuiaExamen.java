/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package guiaexamen;

import static guiaexamen.gestorCSV.exportarDatosNIO;
import static guiaexamen.gestorCSV.importarDatosIO;
import static guiaexamen.gestorCSV.prepararEntorno;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author erick
 */
public class GuiaExamen {

     public static void main(String[] args) {

        prepararEntorno();

        List<String> trabajadores = Arrays.asList(
                "Carlos Slim ,10.0",
                "Erick Musk,9.8",
                "Benja Gates,9.5"
        );

        exportarDatosNIO(trabajadores);

        importarDatosIO();
    }
}
