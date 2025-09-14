import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Crear ventana para login
        JFrame frame = new JFrame("Login Colegio");
        Panel loginPanel = new Panel(); // Crear objeto del panel de login

        frame.setContentPane(loginPanel.getPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Listener para el botón de iniciar sesión
        loginPanel.addLoginListener(e -> {
            String usuario = loginPanel.getUsuario();
            String contrasena = loginPanel.getContrasena();

            boolean loginValido = !usuario.isEmpty() && contrasena.length() >= 8;

            if (loginValido) {
                frame.dispose(); // cerrar ventana login

                // Abrir ventana de Registro de Estudiantes
                JFrame registroFrame = new JFrame("Registro de Estudiantes");
                RegistroEstudiantes registroEstudiantes = new RegistroEstudiantes();
                registroFrame.setContentPane(registroEstudiantes.getPanel());
                registroFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                registroFrame.pack();
                registroFrame.setLocationRelativeTo(null);
                registroFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Usuario o contraseña inválidos.");
            }
        });

        // Listener para el botón de registrarse
        loginPanel.addRegistrarseListener(e -> {
            frame.dispose(); // cerrar ventana login

            // Abrir ventana de Registro de Estudiantes
            JFrame registroFrame = new JFrame("Registro de Estudiantes");
            RegistroEstudiantes registroEstudiantes = new RegistroEstudiantes();
            registroFrame.setContentPane(registroEstudiantes.getPanel());
            registroFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            registroFrame.pack();
            registroFrame.setLocationRelativeTo(null);
            registroFrame.setVisible(true);
        });
    }
}
