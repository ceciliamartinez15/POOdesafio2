import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Panel {
    private JPanel panelPrincipal;
    private JTextField usuarioField;
    private JPasswordField contrasenaField;
    private JPasswordField confirmarContrasenaField;
    private JLabel mensajeLabel;

    private JButton btnIniciarSesion;  // ✔ Campo declarado correctamente
    private JButton btnRegistrarse;

    public Panel() {
        panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiqueta Usuario
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelPrincipal.add(new JLabel("Usuario:"), gbc);

        // Campo Usuario
        usuarioField = new JTextField(15);
        gbc.gridx = 1;
        gbc.gridy = 0;
        panelPrincipal.add(usuarioField, gbc);

        // Etiqueta Contraseña
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelPrincipal.add(new JLabel("Contraseña:"), gbc);

        // Campo Contraseña
        contrasenaField = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.gridy = 1;
        panelPrincipal.add(contrasenaField, gbc);

        // Botón Iniciar sesión
        btnIniciarSesion = new JButton("Iniciar sesión");
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelPrincipal.add(btnIniciarSesion, gbc);

        // Botón Registrarse
        btnRegistrarse = new JButton("Registrarse");
        gbc.gridx = 1;
        gbc.gridy = 2;
        panelPrincipal.add(btnRegistrarse, gbc);
    }

    public JPanel getPanel() {
        return panelPrincipal;
    }

    public String getUsuario() {
        return usuarioField.getText().trim();
    }

    public String getContrasena() {
        return new String(contrasenaField.getPassword());
    }

    public void addLoginListener(ActionListener listener) {
        btnIniciarSesion.addActionListener(listener);
    }

    public void addRegistrarseListener(ActionListener listener) {
        btnRegistrarse.addActionListener(listener);
    }
}
