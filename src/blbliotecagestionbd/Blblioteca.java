package blbliotecagestionbd;

import java.util.Scanner;

public class Blblioteca {

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Libroabasedatos dao = new Libroabasedatos();

        int opcion;

        do {
            System.out.println("\n1. Agregar libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Eliminar libro");
            System.out.println("4. Buscar libro");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    dao.agregarLibro(new Libro(titulo, autor));
                    break;

                case 2:
                    dao.obtenerLibros().forEach(l ->
                        System.out.println(
                            l.getId() + " - " +
                            l.getTitulo() + " - " +
                            l.getAutor()
                        )
                    );
                    break;

                case 3:
                    System.out.print("ID a eliminar: ");
                    int id = sc.nextInt();
                    dao.eliminarLibro(id);
                    break;

                case 4:
                    System.out.print("Buscar título: ");
                    String buscar = sc.nextLine();
                    dao.buscarLibro(buscar);
                    break;
            }

        } while (opcion != 0);
    }
}