package sistemabancario;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class LoginFrame extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;
    private JButton btnCrearCuenta;
    private HashMap<String, Usuario> usuarios;
    private JLabel lblTitulo;
    
    public LoginFrame() {
        initComponents();
        usuarios = new HashMap<>();
        cargarUsuariosDemo();
    }
    
    private void cargarUsuariosDemo() {
        // Usuarios de demostración
        usuarios.put("admin", new Usuario("Juan", "Pérez", "V-12345678", 
                "admin", "1234", "0101-2345-6789-0123"));
        usuarios.put("maria", new Usuario("María", "González", "V-87654321", 
                "maria", "5678", "0101-9876-5432-1098"));
    }
    
    private void initComponents() {
        setTitle("Sistema Bancario - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(45, 45, 48));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        // Panel de título
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(45, 45, 48));
        lblTitulo = new JLabel("BANCO DIGITAL");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitulo.setForeground(new Color(0, 120, 215));
        titlePanel.add(lblTitulo);
        
        // Panel de formulario
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(60, 63, 65));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80), 1),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Etiqueta de usuario
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblUsuario.setForeground(Color.WHITE);
        formPanel.add(lblUsuario, gbc);
        
        // Campo de usuario
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        txtUsuario = new JTextField(20);
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(txtUsuario, gbc);
        
        // Etiqueta de contraseña
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblContrasena.setForeground(Color.WHITE);
        formPanel.add(lblContrasena, gbc);
        
        // Campo de contraseña
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        txtContrasena = new JPasswordField(20);
        txtContrasena.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formPanel.add(txtContrasena, gbc);
        
        // Panel de botones
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(new Color(60, 63, 65));
        
        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(0, 120, 215));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setPreferredSize(new Dimension(140, 40));
        
        btnCrearCuenta = new JButton("Crear Cuenta");
        btnCrearCuenta.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCrearCuenta.setBackground(new Color(45, 45, 48));
        btnCrearCuenta.setForeground(Color.WHITE);
        btnCrearCuenta.setFocusPainted(false);
        btnCrearCuenta.setBorderPainted(false);
        btnCrearCuenta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCrearCuenta.setPreferredSize(new Dimension(140, 40));
        
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnCrearCuenta);
        formPanel.add(buttonPanel, gbc);
        
        // Agregar acción al botón de login
        btnLogin.addActionListener(e -> {
            String usuario = txtUsuario.getText();
            String contrasena = new String(txtContrasena.getPassword());
            
            if (usuario.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (usuarios.containsKey(usuario)) {
                Usuario user = usuarios.get(usuario);
                if (user.getContrasena().equals(contrasena)) {
                    dispose(); // Cerrar ventana de login
                    new MainFrame(user, usuarios).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Contraseña incorrecta", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado", 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        // Agregar acción al botón de crear cuenta
        btnCrearCuenta.addActionListener(e -> {
            new CrearCuentaFrame(this, usuarios).setVisible(true);
        });
        
        // Agregar paneles al frame
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }
}