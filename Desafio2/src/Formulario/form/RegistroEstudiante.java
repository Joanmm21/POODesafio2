package Formulario.form;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistroEstudiante {
    private JPanel Panel;
    private JTextField txtNombre;
    private JTextField txtEdad;
    private JTextField txtTelefono;
    private JFormattedTextField txtDireccion;
    private JTextField txtEstudiante;
    private JTextField txtGrado;
    private JTextField txtMateria;
    private JTextField txtNotafinal;
    private JComboBox<String> cmbregistro;
    private JButton btnEstudiantes;
    private JButton btnNotas;
    private JButton btnEliminarEstudiantes;
    private JButton btnEliminarNotas;


    public RegistroEstudiante() {

        //Boton para la gestion de estudiantes
        btnEstudiantes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                String edadStr = txtEdad.getText().trim();
                String direccion = txtDireccion.getText().trim();
                String telefono = txtTelefono.getText().trim();

                // Validacion del nombre (solo letras y espacios, no vacío)
                if (nombre.isEmpty() || !nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ ]+$")) {
                    JOptionPane.showMessageDialog(null,
                            "El nombre es obligatorio y debe contener solo letras y espacios.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validacion para edad (numeros enteros y positivo entre 5 y 25)
                if (!edadStr.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null,
                            "Edad debe ser un número entero.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int edad = Integer.parseInt(edadStr);
                if (edad < 5 || edad > 25) {
                    JOptionPane.showMessageDialog(null,
                            "La edad debe estar entre 5 y 25 años.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (direccion.length() < 5) {
                    JOptionPane.showMessageDialog(null,
                            "La dirección debe tener al menos 5 caracteres.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!telefono.matches("\\d{8}")) {
                    JOptionPane.showMessageDialog(null,
                            "El teléfono debe tener exactamente 8 dígitos numéricos.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String resumen = "Estudiante: " + nombre + " | Edad: " + edad +
                        " | Dirección: " + direccion + " | Tel: " + telefono;
                cmbregistro.addItem(resumen);
                JOptionPane.showMessageDialog(null, "Datos del estudiante guardados exitosamente.");
            }
        });

        // Botón: Ingresar notas
        btnNotas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String estudiante = txtEstudiante.getText().trim();
                String grado = txtGrado.getText().trim();
                String materia = txtMateria.getText().trim();
                String notafinalStr = txtNotafinal.getText().trim();

                // Validar campos vacíos
                if (estudiante.isEmpty() || grado.isEmpty() || materia.isEmpty() || notafinalStr.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Todos los campos deben estar completos.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validar que nota sea número positivo
                if (!notafinalStr.matches("\\d+(\\.\\d+)?")) {
                    JOptionPane.showMessageDialog(null,
                            "La nota final debe ser un número positivo. Se permiten decimales.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double nota = Double.parseDouble(notafinalStr);
                if (nota < 0 || nota > 10) {
                    JOptionPane.showMessageDialog(null,
                            "La nota debe estar entre 0 y 10.",
                            "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Verificar duplicado: misma materia, estudiante y grado
                String clave = estudiante + "-" + grado + "-" + materia;
                for (int i = 0; i < cmbregistro.getItemCount(); i++) {
                    String item = cmbregistro.getItemAt(i);
                    if (item.contains(clave)) {
                        JOptionPane.showMessageDialog(null,
                                "Ya existe una nota registrada para este estudiante, grado y materia.",
                                "Error de duplicación", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }

                String resumenNota = "Nota: " + estudiante + " | Grado: " + grado +
                        " | Materia: " + materia + " | Nota Final: " + nota;
                cmbregistro.addItem(resumenNota);

                JOptionPane.showMessageDialog(null, "Nota final guardada exitosamente.");
            }
        });
        btnEliminarEstudiantes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Eliminar datos del registro de estudiante
                Object seleccionado = cmbregistro.getSelectedItem();
                if (seleccionado == null) {
                    JOptionPane.showMessageDialog(null,
                            "Seleccione un registro para eliminar.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Confirmar eliminación
                int opcion = JOptionPane.showConfirmDialog(null,
                        "¿Está seguro de que desea eliminar este registro?\n" + seleccionado.toString(),
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION);
                if (opcion != JOptionPane.YES_OPTION) {
                    return;
                }

                // Eliminar el ítem seleccionado
                cmbregistro.removeItem(seleccionado);

                JOptionPane.showMessageDialog(null,
                        "Registro eliminado exitosamente.",
                        "Eliminación",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
            }


    public JPanel getPanel() {
        return Panel;
    }
}