package sistemabancario;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class CrearCuentaFrame extends JFrame {
    private JTextField txtNombre, txtApellido, txtCedula, txtUsuario, txtConfirmarUsuario;
    private JPasswordField txtContrasena, txtConfirmarContrasena;
    private JButton btnCrear, btnCancelar;
    private LoginFrame parent;
    private HashMap<String, Usuario> usuarios;
    
    public CrearCuentaFrame(LoginFrame parent, HashMap<String, Usuario> usuarios) {
        this.parent = parent;
        this.usuarios = usuarios;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Crear Nueva Cuenta");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(45, 45, 48));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel lblTitulo = new JLabel("REGISTRO DE NUEVA CUENTA");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(0, 120, 215));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(60, 63, 65));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Campos del formulario
        String[] labels = {"Nombre:", "Apellido:", "Cédula:", "Usuario:", "Confirmar Usuario:", 
                          "Contraseña:", "Confirmar Contraseña:"};
        JTextField[] fields = new JTextField[7];
        
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            JLabel label = new JLabel(labels[i]);
            label.setForeground(Color.WHITE);
            formPanel.add(label, gbc);
            
            gbc.gridx = 1;
            if (i < 5) {
                fields[i] = new JTextField(20);
                formPanel.add(fields[i], gbc);
            } else {
                JPasswordField pf = new JPasswordField(20);
                formPanel.add(pf, gbc);
                if (i == 5) txtContrasena = pf;
                else txtConfirmarContrasena = pf;
            }
        }
        
        txtNombre = fields[0];
        txtApellido = fields[1];
        txtCedula = fields[2];
        txtUsuario = fields[3];
        txtConfirmarUsuario = fields[4];
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(new Color(60, 63, 65));
        
        btnCrear = new JButton("Crear Cuenta");
        btnCrear.setBackground(new Color(0, 120, 215));
        btnCrear.setForeground(Color.WHITE);
        btnCrear.setFocusPainted(false);
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(200, 50, 50));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        
        buttonPanel.add(btnCrear);
        buttonPanel.add(btnCancelar);
        
        // Acción del botón crear
        btnCrear.addActionListener(e -> {
            if (validarDatos()) {
                String numeroCuenta = generarNumeroCuenta();
                Usuario nuevoUsuario = new Usuario(
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtCedula.getText(),
                    txtUsuario.getText(),
                    new String(txtContrasena.getPassword()),
                    numeroCuenta
                );
                
                usuarios.put(txtUsuario.getText(), nuevoUsuario);
                JOptionPane.showMessageDialog(this, 
                    "¡Cuenta creada exitosamente!\nNúmero de cuenta: " + numeroCuenta,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
        });
        
        // Acción del botón cancelar
        btnCancelar.addActionListener(e -> dispose());
        
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        mainPanel.add(lblTitulo, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        pack();
        setLocationRelativeTo(parent);
    }
    
    private boolean validarDatos() {
        // Validaciones básicas
        if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() ||
            txtCedula.getText().isEmpty() || txtUsuario.getText().isEmpty() ||
            new String(txtContrasena.getPassword()).isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!txtUsuario.getText().equals(txtConfirmarUsuario.getText())) {
            JOptionPane.showMessageDialog(this, "Los usuarios no coinciden", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!new String(txtContrasena.getPassword()).equals(new String(txtConfirmarContrasena.getPassword()))) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (usuarios.containsKey(txtUsuario.getText())) {
            JOptionPane.showMessageDialog(this, "El usuario ya existe", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private String generarNumeroCuenta() {
        return "0101-" + 
               String.format("%04d", (int)(Math.random() * 10000)) + "-" +
               String.format("%04d", (int)(Math.random() * 10000)) + "-" +
               String.format("%04d", (int)(Math.random() * 10000));
    }
}