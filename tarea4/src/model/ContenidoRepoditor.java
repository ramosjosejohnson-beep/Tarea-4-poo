package model;

import java.io.*;
import java.util.*;

public class ContenidoRepoditor {

    private List<ContenidoAudiovisual> contenidos = new ArrayList<>();

    // SRP: esta clase solo maneja datos y archivos
    public void cargarDesdeCSV(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");

                if (partes[0].equals("pelicula")) {
                    contenidos.add(
                        new Pelicula(
                            partes[1],
                            Integer.parseInt(partes[2]),
                            partes[3]
                        )
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }

    public void guardarCSV(String ruta) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ruta))) {

            for (ContenidoAudiovisual c : contenidos) {
                if (c instanceof Pelicula p) {
                    pw.println("pelicula," + p.getTitulo() + "," + p.getAnio() + "," + p.getDirector());
                }
            }

        } catch (IOException e) {
            System.out.println("Error al escribir archivo: " + e.getMessage());
        }
    }

    public List<ContenidoAudiovisual> getContenidos() {
        return contenidos;
    }

    public void agregar(ContenidoAudiovisual c) {
        contenidos.add(c);
    }
}
