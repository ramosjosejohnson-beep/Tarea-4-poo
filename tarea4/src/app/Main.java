package app;

import controler.Controlador;
import model.ContenidoRepoditor;
import view.ContenidoView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ContenidoRepoditor repo = new ContenidoRepoditor();
        ContenidoView view = new ContenidoView();
        Controlador controller = new Controlador(repo, view);

        try (Scanner sc = new Scanner(System.in)) {
			int opcion;

			do {
			    System.out.println("\n=== MENÚ CONTENIDO AUDIOVISUAL ===");
			    System.out.println("1. Cargar desde archivo");
			    System.out.println("2. Guardar en archivo");
			    System.out.println("3. Mostrar contenidos");
			    System.out.println("4. Agregar película");
			    System.out.println("0. Salir");

			    opcion = sc.nextInt(); sc.nextLine();

			    switch (opcion) {
			        case 1 -> controller.cargarArchivo("datos.csv");
			        case 2 -> controller.guardarArchivo("datos.csv");
			        case 3 -> controller.mostrarTodos();
			        case 4 -> {
			            System.out.print("Título: ");
			            String t = sc.nextLine();
			            System.out.print("Año: ");
			            int a = sc.nextInt(); sc.nextLine();
			            System.out.print("Director: ");
			            String d = sc.nextLine();
			            controller.agregarPelicula(t, a, d);
			        }
			        case 0 -> System.out.println("Saliendo...");
			    }

			} while (opcion != 0);
		}
    }
}
