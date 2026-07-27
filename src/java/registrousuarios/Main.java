package registrousuarios;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO dao = new UsuarioDAO();

        try {
            // Datos de prueba - cámbialos si quieres probar con otro usuario
            Usuario nuevo = new Usuario("1234567890", "Juan", "Pérez", "juan@correo.com", "3001234567");

            if (dao.existeDuplicado(nuevo.getDocumento(), nuevo.getCorreo())) {
                System.out.println("Ya existe un usuario con ese documento o correo.");
            } else {
                boolean ok = dao.insertar(nuevo);
                System.out.println(ok ? "Usuario insertado correctamente." : "No se pudo insertar.");
            }

            System.out.println("\nListado de usuarios:");
            List<Usuario> usuarios = dao.consultarTodos();
            for (Usuario u : usuarios) {
                System.out.println(u.getId() + " - " + u.getNombres() + " " + u.getApellidos()
                        + " - Doc: " + u.getDocumento() + " - " + u.getCorreo() + " - " + u.getTelefono());
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}