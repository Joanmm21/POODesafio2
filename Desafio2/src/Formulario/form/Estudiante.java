package Formulario.form;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Estudiante {
    private JTextField txtNombre;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JPasswordField txtContraseña;
    private JButton registrarseButton;
    private JPanel Panel;

    public Estudiante() {
        btnIngresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String password = String.valueOf(txtPassword.getPassword());

                if (nombre.equals("admin") && password.equals("12345678")) {
                    JOptionPane.showMessageDialog(null, "Acceso con exito");

                    // Crear instancia del formulario RegistroEstudiante
                    RegistroEstudiante registro = new RegistroEstudiante();

                    // Mostrar ventana de RegistroEstudiante
                    JFrame frame = new JFrame("Registro de Estudiantes");
                    frame.setContentPane(registro.getPanel()); //
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.pack();
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);

                    // Cerrar ventana de login actual
                    SwingUtilities.getWindowAncestor(btnIngresar).dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
                }
            }
        });
        registrarseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nombre = txtUsuario.getText();
                String password = String.valueOf(txtContraseña.getPassword()).trim();

                // Validación: nombre no debe estar vacío
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "El nombre no puede estar vacío.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validación: password no debe estar vacío
                if (password.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "La contraseña no puede estar vacía.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Validación: password mínimo 8 caracteres
                if (password.length() < 8) {
                    JOptionPane.showMessageDialog(null,
                            "La contraseña debe tener al menos 8 caracteres.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Si todo está correcto
                JOptionPane.showMessageDialog(null,
                        "Registro exitoso para: " + nombre,
                        "Registro",
                        JOptionPane.INFORMATION_MESSAGE);

            }
        });
            }


    public JPanel getPanel() {
        return Panel;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Estudiante");
        frame.setContentPane(new Estudiante().getPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}