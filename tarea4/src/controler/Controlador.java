package controler;

import model.*;
import view.ContenidoView;

public class Controlador {

    private ContenidoRepoditor repo;
    private ContenidoView view;

    public Controlador(ContenidoRepoditor repo, ContenidoView view) {
        this.repo = repo;
        this.view = view;
    }

    public void cargarArchivo(String ruta) {
        repo.cargarDesdeCSV(ruta);
        view.mostrarMensaje("Datos cargados correctamente.");
    }

    public void guardarArchivo(String ruta) {
        repo.guardarCSV(ruta);
        view.mostrarMensaje("Datos guardados correctamente.");
    }

    public void mostrarTodos() {
        view.mostrarLista(repo.getContenidos());
    }

    public void agregarPelicula(String titulo, int anio, String director) {
        repo.agregar(new Pelicula(titulo, anio, director));
        view.mostrarMensaje("Película agregada correctamente.");
    }
}
