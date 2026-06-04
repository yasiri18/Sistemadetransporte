package blbliotecagestionbd;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Libroabasedatos {

    // INSERT
    public void agregarLibro(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";

        try (Connection con = Conexionbase.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.executeUpdate();

            System.out.println("Libro agregado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public List<Libro> obtenerLibros() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";

        try (Connection con = Conexionbase.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Libro libro = new Libro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor")
                );
                lista.add(libro);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // DELETE
    public void eliminarLibro(int id) {
        String sql = "DELETE FROM libros WHERE id = ?";

        try (Connection con = Conexionbase.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Libro eliminado");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // BUSCAR (WHERE)
    public void buscarLibro(String titulo) {
        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";

        try (Connection con = Conexionbase.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + titulo + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("titulo") + " - " +
                    rs.getString("autor")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 

