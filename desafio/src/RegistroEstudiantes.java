import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class RegistroEstudiantes {
    private JPanel panel;
    private JTextField nombreField;
    private JTextField edadField;
    private JTextField direccionField;
    private JTextField telefonoField;
    private JButton btnRegistrar;
    private JButton btnRegistrarEstudiante;
    private JButton btnRegistrarNotas;


    private JComboBox<String> comboEstudiantes;
    private JTextField nota1Field;
    private JTextField nota2Field;
    private JButton btnRegistrarNota;
    private JButton btnActualizarNota;
    private JButton btnEliminarNota;

    private JTable tablaEstudiantes;
    private DefaultTableModel tablaModelo;

    private JButton btnEliminarEstudiante;
    private JButton btnActualizarEstudiante;

    private JLabel mensajeLabel;

    private ArrayList<Estudiante> estudiantes;

    private int selectedStudentIndex = -1;

    public RegistroEstudiantes() {
        estudiantes = new ArrayList<>();

        panel = new JPanel(new BorderLayout(10, 10));

        // Panel para registro estudiante
        JPanel panelRegistro = new JPanel(new GridLayout(5, 2, 5, 5));
        nombreField = new JTextField();
        edadField = new JTextField();
        direccionField = new JTextField();
        telefonoField = new JTextField();
        btnRegistrarEstudiante = new JButton("Registrar Estudiante");

        panelRegistro.add(new JLabel("Nombre:"));
        panelRegistro.add(nombreField);
        panelRegistro.add(new JLabel("Edad:"));
        panelRegistro.add(edadField);
        panelRegistro.add(new JLabel("Dirección:"));
        panelRegistro.add(direccionField);
        panelRegistro.add(new JLabel("Teléfono:"));
        panelRegistro.add(telefonoField);
        panelRegistro.add(btnRegistrarEstudiante);

        mensajeLabel = new JLabel(" ");
        panelRegistro.add(mensajeLabel);

        panel.add(panelRegistro, BorderLayout.NORTH);

        // Panel para notas
        JPanel panelNotas = new JPanel(new FlowLayout());
        comboEstudiantes = new JComboBox<>();
        nota1Field = new JTextField(5);
        nota2Field = new JTextField(5);
        btnRegistrarNota = new JButton("Registrar Notas");
        btnActualizarNota = new JButton("Actualizar Notas");
        btnEliminarNota = new JButton("Eliminar Notas");

        panelNotas.add(new JLabel("Seleccionar Estudiante:"));
        panelNotas.add(comboEstudiantes);
        panelNotas.add(new JLabel("Nota 1:"));
        panelNotas.add(nota1Field);
        panelNotas.add(new JLabel("Nota 2:"));
        panelNotas.add(nota2Field);
        panelNotas.add(btnRegistrarNota);
        panelNotas.add(btnActualizarNota);
        panelNotas.add(btnEliminarNota);

        panel.add(panelNotas, BorderLayout.CENTER);

        // Panel inferior: tabla y botones
        JPanel panelInferior = new JPanel(new BorderLayout());

        tablaModelo = new DefaultTableModel(new String[]{"Nombre", "Edad", "Dirección", "Teléfono", "Nota 1", "Nota 2"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaEstudiantes = new JTable(tablaModelo);
        JScrollPane scrollPane = new JScrollPane(tablaEstudiantes);
        panelInferior.add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotonesEstudiante = new JPanel();
        btnEliminarEstudiante = new JButton("Eliminar Estudiante");
        btnActualizarEstudiante = new JButton("Actualizar Estudiante");

        panelBotonesEstudiante.add(btnEliminarEstudiante);
        panelBotonesEstudiante.add(btnActualizarEstudiante);

        panelInferior.add(panelBotonesEstudiante, BorderLayout.SOUTH);

        panel.add(panelInferior, BorderLayout.SOUTH);

        // Listeners
        btnRegistrarEstudiante.addActionListener(e -> registrarEstudiante());
        btnEliminarEstudiante.addActionListener(e -> eliminarEstudiante());
        btnActualizarEstudiante.addActionListener(e -> cargarEstudianteParaActualizar());

        btnRegistrarNota.addActionListener(e -> registrarNotas());
        btnActualizarNota.addActionListener(e -> actualizarNotas());
        btnEliminarNota.addActionListener(e -> eliminarNotas());

        tablaEstudiantes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = tablaEstudiantes.getSelectedRow();
                if (fila >= 0) {
                    selectedStudentIndex = fila;
                    cargarEstudianteEnCampos(fila);
                    cargarNotasEnCampos(fila);
                }
            }
        });

        actualizarComboEstudiantes();
        actualizarTabla();

        JFrame frame = new JFrame("Registro de Estudiantes");
        frame.setContentPane(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void registrarEstudiante() {
        String nombre = nombreField.getText().trim();
        String edadStr = edadField.getText().trim();
        String direccion = direccionField.getText().trim();
        String telefono = telefonoField.getText().trim();

        if (!validarNombre(nombre)) {
            mostrarMensaje("Nombre inválido (solo letras y espacios).");
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(edadStr);
            if (edad < 5 || edad > 25) {
                mostrarMensaje("Edad debe estar entre 5 y 25 años.");
                return;
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Edad debe ser un número entero.");
            return;
        }

        if (direccion.length() < 5) {
            mostrarMensaje("Dirección demasiado corta.");
            return;
        }

        if (!telefono.matches("\\d{8}")) {
            mostrarMensaje("Teléfono debe tener 8 dígitos numéricos.");
            return;
        }

        if (selectedStudentIndex == -1) {
            // Registrar nuevo
            Estudiante e = new Estudiante(nombre, edad, direccion, telefono);
            estudiantes.add(e);
            mostrarMensaje("Estudiante registrado exitosamente.");
        } else {
            // Actualizar estudiante existente
            actualizarEstudiante();
            return;
        }

        limpiarCampos();
        actualizarComboEstudiantes();
        actualizarTabla();
    }

    private void actualizarEstudiante() {
        if (selectedStudentIndex < 0 || selectedStudentIndex >= estudiantes.size()) {
            mostrarMensaje("Error al actualizar estudiante.");
            return;
        }

        String nombre = nombreField.getText().trim();
        String edadStr = edadField.getText().trim();
        String direccion = direccionField.getText().trim();
        String telefono = telefonoField.getText().trim();

        if (!validarNombre(nombre)) {
            mostrarMensaje("Nombre inválido (solo letras y espacios).");
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(edadStr);
            if (edad < 5 || edad > 25) {
                mostrarMensaje("Edad debe estar entre 5 y 25 años.");
                return;
            }
        } catch (NumberFormatException ex) {
            mostrarMensaje("Edad debe ser un número entero.");
            return;
        }

        if (direccion.length() < 5) {
            mostrarMensaje("Dirección demasiado corta.");
            return;
        }

        if (!telefono.matches("\\d{8}")) {
            mostrarMensaje("Teléfono debe tener 8 dígitos numéricos.");
            return;
        }

        Estudiante e = estudiantes.get(selectedStudentIndex);
        e.setNombre(nombre);
        e.setEdad(edad);
        e.setDireccion(direccion);
        e.setTelefono(telefono);

        mostrarMensaje("Estudiante actualizado exitosamente.");
        limpiarCampos();
        actualizarComboEstudiantes();
        actualizarTabla();
        btnRegistrarEstudiante.setText("Registrar Estudiante");
        selectedStudentIndex = -1;
    }

    private void registrarNotas() {
        int indice = comboEstudiantes.getSelectedIndex();
        if (indice < 0) {
            mostrarMensaje("Selecciona un estudiante para registrar las notas.");
            return;
        }

        Double n1 = parseNota(nota1Field.getText().trim());
        Double n2 = parseNota(nota2Field.getText().trim());

        if (n1 == null || n2 == null) {
            mostrarMensaje("Notas inválidas. Ingresar números entre 0 y 100.");
            return;
        }

        Estudiante e = estudiantes.get(indice);
        e.setNota1(n1);
        e.setNota2(n2);

        mostrarMensaje("Notas registradas para " + e.getNombre());
        limpiarCamposNotas();
        actualizarTabla();
    }

    private void actualizarNotas() {
        int indice = comboEstudiantes.getSelectedIndex();
        if (indice < 0) {
            mostrarMensaje("Selecciona un estudiante para actualizar las notas.");
            return;
        }

        Double n1 = parseNota(nota1Field.getText().trim());
        Double n2 = parseNota(nota2Field.getText().trim());

        if (n1 == null || n2 == null) {
            mostrarMensaje("Notas inválidas. Ingresar números entre 0 y 100.");
            return;
        }

        Estudiante e = estudiantes.get(indice);
        e.setNota1(n1);
        e.setNota2(n2);

        mostrarMensaje("Notas actualizadas para " + e.getNombre());
        limpiarCamposNotas();
        actualizarTabla();
    }

    private void eliminarNotas() {
        int indice = comboEstudiantes.getSelectedIndex();
        if (indice < 0) {
            mostrarMensaje("Selecciona un estudiante para eliminar las notas.");
            return;
        }

        Estudiante e = estudiantes.get(indice);
        e.setNota1(null);
        e.setNota2(null);

        mostrarMensaje("Notas eliminadas para " + e.getNombre());
        limpiarCamposNotas();
        actualizarTabla();
    }

    private Double parseNota(String texto) {
        try {
            double nota = Double.parseDouble(texto);
            if (nota < 0 || nota > 100) return null;
            return nota;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void eliminarEstudiante() {
        int fila = tablaEstudiantes.getSelectedRow();
        if (fila < 0) {
            mostrarMensaje("Selecciona un estudiante para eliminar.");
            return;
        }
        estudiantes.remove(fila);
        mostrarMensaje("Estudiante eliminado.");
        limpiarCampos();
        actualizarComboEstudiantes();
        actualizarTabla();
        selectedStudentIndex = -1;
    }

    private void cargarEstudianteParaActualizar() {
        int fila = tablaEstudiantes.getSelectedRow();
        if (fila < 0) {
            mostrarMensaje("Selecciona un estudiante para actualizar.");
            return;
        }
        selectedStudentIndex = fila;
        cargarEstudianteEnCampos(fila);
        cargarNotasEnCampos(fila);
        btnRegistrarEstudiante.setText("Guardar Cambios");
    }

    private void cargarEstudianteEnCampos(int index) {
        if (index < 0 || index >= estudiantes.size()) return;
        Estudiante e = estudiantes.get(index);
        nombreField.setText(e.getNombre());
        edadField.setText(String.valueOf(e.getEdad()));
        direccionField.setText(e.getDireccion());
        telefonoField.setText(e.getTelefono());
    }

    private void cargarNotasEnCampos(int index) {
        if (index < 0 || index >= estudiantes.size()) return;
        Estudiante e = estudiantes.get(index);
        nota1Field.setText(e.getNota1() != null ? String.valueOf(e.getNota1()) : "");
        nota2Field.setText(e.getNota2() != null ? String.valueOf(e.getNota2()) : "");
        comboEstudiantes.setSelectedIndex(index);
    }

    private void actualizarComboEstudiantes() {
        comboEstudiantes.removeAllItems();
        for (Estudiante e : estudiantes) {
            comboEstudiantes.addItem(e.getNombre());
        }
    }

    private void actualizarTabla() {
        tablaModelo.setRowCount(0);
        for (Estudiante e : estudiantes) {
            tablaModelo.addRow(new Object[]{
                    e.getNombre(),
                    e.getEdad(),
                    e.getDireccion(),
                    e.getTelefono(),
                    e.getNota1() != null ? e.getNota1() : "",
                    e.getNota2() != null ? e.getNota2() : ""
            });
        }
    }

    private void limpiarCampos() {
        nombreField.setText("");
        edadField.setText("");
        direccionField.setText("");
        telefonoField.setText("");
        btnRegistrarEstudiante.setText("Registrar Estudiante");
        selectedStudentIndex = -1;
    }

    private void limpiarCamposNotas() {
        nota1Field.setText("");
        nota2Field.setText("");
        comboEstudiantes.setSelectedIndex(-1);
    }

    private void mostrarMensaje(String mensaje) {
        mensajeLabel.setText(mensaje);
    }

    private boolean validarNombre(String nombre) {
        return nombre.matches("[a-zA-Z ]+");
    }

    // Clase interna Estudiante
    static class Estudiante {
        private String nombre;
        private int edad;
        private String direccion;
        private String telefono;
        private Double nota1;
        private Double nota2;

        public Estudiante(String nombre, int edad, String direccion, String telefono) {
            this.nombre = nombre;
            this.edad = edad;
            this.direccion = direccion;
            this.telefono = telefono;
            this.nota1 = null;
            this.nota2 = null;
        }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public int getEdad() { return edad; }
        public void setEdad(int edad) { this.edad = edad; }

        public String getDireccion() { return direccion; }
        public void setDireccion(String direccion) { this.direccion = direccion; }

        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }

        public Double getNota1() { return nota1; }
        public void setNota1(Double nota1) { this.nota1 = nota1; }

        public Double getNota2() { return nota2; }
        public void setNota2(Double nota2) { this.nota2 = nota2; }
    }

    public JPanel getPanel() {
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistroEstudiantes::new);
    }
}
