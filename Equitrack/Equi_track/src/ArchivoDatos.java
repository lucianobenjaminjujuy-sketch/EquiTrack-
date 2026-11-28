


import java.io.*;
import java.util.ArrayList;

public class ArchivoDatos {

    private String archivo = "equipos.csv";

    // Leer los equipos del archivo CSV
    public ArrayList<String[]> cargar() {

        ArrayList<String[]> equipos = new ArrayList<>();

        try {

            BufferedReader lector = new BufferedReader(
                    new FileReader(archivo));

            String linea;

            // Saltamos el encabezado
            lector.readLine();

            while ((linea = lector.readLine()) != null) {

                String[] datos = linea.split(";", -1);

                if (datos.length == 6) {
                    equipos.add(datos);
                }
            }

            lector.close();

        } catch (IOException e) {

            System.out.println("Error al leer el archivo CSV.");

        }

        return equipos;
    }

    // Guardar los equipos en el archivo CSV
    public void guardar(ArrayList<String[]> equipos) {

        try {

            BufferedWriter escritor = new BufferedWriter(
                    new FileWriter(archivo));

            escritor.write("codigo;nombre;categoria;disponible;prestado_a;fecha_prestamo");
            escritor.newLine();

            for (String[] equipo : equipos) {

                escritor.write(
                        equipo[0] + ";"
                        + equipo[1] + ";"
                        + equipo[2] + ";"
                        + equipo[3] + ";"
                        + equipo[4] + ";"
                        + equipo[5]
                );

                escritor.newLine();
            }

            escritor.close();

        } catch (IOException e) {

            System.out.println("Error al guardar el archivo CSV.");

        }
    }
}
