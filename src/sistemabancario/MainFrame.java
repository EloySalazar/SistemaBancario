package sistemabancario;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

public class MainFrame extends JFrame {
    private Usuario usuario;
    private HashMap<String, Usuario> usuarios;
    private JLabel lblSaldo, lblNombre, lblNumeroCuenta;
    private JPanel panelTransacciones;
    
    public MainFrame(Usuario usuario, HashMap<String, Usuario> usuarios) {
        this.usuario = usuario;
        this.usuarios = usuarios;
        initComponents();
        cargarDatosUsuario();
        cargarTransacciones();
    }
    
    private void initComponents() {
        setTitle("Sistema Bancario - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Panel principal con BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(45, 45, 48));
        
        // BARRA SUPERIOR (Header)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 120, 215));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Información del usuario a la izquierda
        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        userInfoPanel.setBackground(new Color(0, 120, 215));
        
        lblNombre = new JLabel();
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblNombre.setForeground(Color.WHITE);
        
        lblNumeroCuenta = new JLabel();
        lblNumeroCuenta.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNumeroCuenta.setForeground(new Color(220, 220, 220));
        
        userInfoPanel.add(lblNombre);
        userInfoPanel.add(Box.createHorizontalStrut(20));
        userInfoPanel.add(lblNumeroCuenta);
        
        // Botón cerrar sesión a la derecha
        JButton btnLogout = new JButton("Cerrar Sesión");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setBackground(new Color(200, 50, 50));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        
        headerPanel.add(userInfoPanel, BorderLayout.WEST);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        
        // PANEL CENTRAL
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(45, 45, 48));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // PANEL DE SALDO
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 0.3;
        
        JPanel saldoPanel = crearPanelConTitulo("SALDO DISPONIBLE", new Color(60, 63, 65));
        saldoPanel.setLayout(new BorderLayout());
        
        lblSaldo = new JLabel("$0.00", SwingConstants.CENTER);
        lblSaldo.setFont(new Font("Segoe UI", Font.BOLD, 48));
        lblSaldo.setForeground(new Color(0, 200, 100));
        
        JLabel lblInfoSaldo = new JLabel("Última actualización: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()), SwingConstants.CENTER);
        lblInfoSaldo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfoSaldo.setForeground(Color.GRAY);
        
        saldoPanel.add(lblSaldo, BorderLayout.CENTER);
        saldoPanel.add(lblInfoSaldo, BorderLayout.SOUTH);
        centerPanel.add(saldoPanel, gbc);
        
        // PANEL DE ÚLTIMAS TRANSACCIONES
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weighty = 0.7;
        
        JPanel transaccionesPanel = crearPanelConTitulo("ÚLTIMAS TRANSACCIONES", new Color(60, 63, 65));
        transaccionesPanel.setLayout(new BorderLayout());
        
        panelTransacciones = new JPanel();
        panelTransacciones.setLayout(new BoxLayout(panelTransacciones, BoxLayout.Y_AXIS));
        panelTransacciones.setBackground(new Color(60, 63, 65));
        
        JScrollPane scrollTransacciones = new JScrollPane(panelTransacciones);
        scrollTransacciones.setBorder(null);
        scrollTransacciones.getVerticalScrollBar().setUnitIncrement(16);
        
        transaccionesPanel.add(scrollTransacciones, BorderLayout.CENTER);
        centerPanel.add(transaccionesPanel, gbc);
        
        // PANEL DE SERVICIOS
        gbc.gridx = 1;
        gbc.gridy = 1;
        
        JPanel serviciosPanel = crearPanelConTitulo("SERVICIOS BANCARIOS", new Color(60, 63, 65));
        serviciosPanel.setLayout(new GridLayout(4, 1, 10, 10));
        
        // Botones de servicios
        JButton btnPagoMovil = crearBotonServicio("PAGO MÓVIL", "💸");
        JButton btnTransferencia = crearBotonServicio("TRANSFERENCIA", "↔️");
        JButton btnServicios = crearBotonServicio("PAGAR SERVICIOS", "💡");
        JButton btnTarjeta = crearBotonServicio("TARJETA", "💳");
        
        // Agregar acciones a los botones
        btnPagoMovil.addActionListener(e -> abrirPagoMovil());
        btnTransferencia.addActionListener(e -> abrirTransferencia());
        btnServicios.addActionListener(e -> abrirPagarServicios());
        btnTarjeta.addActionListener(e -> abrirInformacionTarjeta());
        
        serviciosPanel.add(btnPagoMovil);
        serviciosPanel.add(btnTransferencia);
        serviciosPanel.add(btnServicios);
        serviciosPanel.add(btnTarjeta);
        
        centerPanel.add(serviciosPanel, gbc);
        
        // Agregar paneles al frame
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    private JPanel crearPanelConTitulo(String titulo, Color colorFondo) {
        JPanel panel = new JPanel();
        panel.setBackground(colorFondo);
        
        TitledBorder border = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80), 1),
            titulo
        );
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 14));
        border.setTitleColor(new Color(200, 200, 200));
        panel.setBorder(BorderFactory.createCompoundBorder(
            border,
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        return panel;
    }
    
    private JButton crearBotonServicio(String texto, String icono) {
        JButton boton = new JButton("<html><center>" + icono + "<br>" + texto + "</center></html>");
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(new Color(70, 70, 70));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setHorizontalTextPosition(SwingConstants.CENTER);
        boton.setVerticalTextPosition(SwingConstants.BOTTOM);
        return boton;
    }
    
    private void cargarDatosUsuario() {
        lblNombre.setText("Bienvenido, " + usuario.getNombreCompleto());
        lblNumeroCuenta.setText("Cuenta: " + usuario.getNumeroCuenta());
        lblSaldo.setText("$" + String.format("%.2f", usuario.getSaldo()));
    }
    
    private void cargarTransacciones() {
        panelTransacciones.removeAll();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        
        for (Transaccion t : usuario.getTransacciones()) {
            JPanel panelTrans = new JPanel(new BorderLayout());
            panelTrans.setBackground(new Color(70, 70, 70));
            panelTrans.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(100, 100, 100)),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
            ));
            panelTrans.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            
            JLabel lblDesc = new JLabel(t.getDescripcion());
            lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lblDesc.setForeground(Color.WHITE);
            
            JLabel lblMonto = new JLabel(t.getFormatoMonto());
            lblMonto.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lblMonto.setForeground(t.getTipo().equals("CREDITO") ? 
                new Color(0, 200, 100) : new Color(255, 100, 100));
            
            JLabel lblFecha = new JLabel(sdf.format(t.getFecha()));
            lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            lblFecha.setForeground(Color.GRAY);
            
            panelTrans.add(lblDesc, BorderLayout.WEST);
            panelTrans.add(lblMonto, BorderLayout.EAST);
            panelTrans.add(lblFecha, BorderLayout.SOUTH);
            
            panelTransacciones.add(panelTrans);
            panelTransacciones.add(Box.createVerticalStrut(5));
        }
        
        panelTransacciones.revalidate();
        panelTransacciones.repaint();
    }
    
    // Método para procesar transacciones de débito
    private void procesarTransaccionDebito(String descripcion, double monto) {
        if (monto <= 0) {
            JOptionPane.showMessageDialog(this, "Monto inválido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (monto > usuario.getSaldo()) {
            JOptionPane.showMessageDialog(this, "Saldo insuficiente", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        usuario.setSaldo(usuario.getSaldo() - monto);
        usuario.agregarTransaccion(new Transaccion(
            descripcion,
            monto,
            "DEBITO",
            new Date()
        ));
        
        cargarDatosUsuario();
        cargarTransacciones();
        JOptionPane.showMessageDialog(this, "Transacción realizada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Métodos para abrir los diferentes servicios
    private void abrirPagoMovil() {
        JDialog dialog = new JDialog(this, "Pago Móvil", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(60, 63, 65));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblTitulo = new JLabel("Realizar Pago Móvil");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setForeground(Color.WHITE);
        panel.add(lblTelefono, gbc);
        
        gbc.gridx = 1;
        JTextField txtTelefono = new JTextField(15);
        panel.add(txtTelefono, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setForeground(Color.WHITE);
        panel.add(lblCedula, gbc);
        
        gbc.gridx = 1;
        JTextField txtCedula = new JTextField(15);
        panel.add(txtCedula, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblBanco = new JLabel("Banco:");
        lblBanco.setForeground(Color.WHITE);
        panel.add(lblBanco, gbc);
        
        gbc.gridx = 1;
        String[] bancos = {"Banco de Venezuela", "Banesco", "Mercantil", "Provincial", "Bancaribe"};
        JComboBox<String> comboBanco = new JComboBox<>(bancos);
        panel.add(comboBanco, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setForeground(Color.WHITE);
        panel.add(lblMonto, gbc);
        
        gbc.gridx = 1;
        JTextField txtMonto = new JTextField(15);
        panel.add(txtMonto, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        
        JButton btnPagar = new JButton("Realizar Pago");
        btnPagar.setBackground(new Color(0, 120, 215));
        btnPagar.setForeground(Color.WHITE);
        btnPagar.setFocusPainted(false);
        btnPagar.addActionListener(e -> {
            try {
                String telefono = txtTelefono.getText().trim();
                String cedula = txtCedula.getText().trim();
                String montoStr = txtMonto.getText().trim();
                
                if (telefono.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el número de teléfono", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (cedula.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese la cédula", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (montoStr.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el monto", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                double monto = Double.parseDouble(montoStr);
                String descripcion = "Pago Móvil a " + telefono + " (" + comboBanco.getSelectedItem() + ")";
                
                int confirmacion = JOptionPane.showConfirmDialog(dialog,
                    "¿Confirmar pago móvil de $" + String.format("%.2f", monto) + 
                    " a " + telefono + "?",
                    "Confirmar Pago Móvil",
                    JOptionPane.YES_NO_OPTION);
                
                if (confirmacion == JOptionPane.YES_OPTION) {
                    procesarTransaccionDebito(descripcion, monto);
                    dialog.dispose();
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Ingrese un monto válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panel.add(btnPagar, gbc);
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void abrirTransferencia() {
        JDialog dialog = new JDialog(this, "Transferencia Bancaria", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(60, 63, 65));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblTitulo = new JLabel("Transferencia Bancaria");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblCuenta = new JLabel("Número de Cuenta:");
        lblCuenta.setForeground(Color.WHITE);
        panel.add(lblCuenta, gbc);
        
        gbc.gridx = 1;
        JTextField txtCuenta = new JTextField(15);
        panel.add(txtCuenta, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblBeneficiario = new JLabel("Nombre del Beneficiario:");
        lblBeneficiario.setForeground(Color.WHITE);
        panel.add(lblBeneficiario, gbc);
        
        gbc.gridx = 1;
        JTextField txtBeneficiario = new JTextField(15);
        panel.add(txtBeneficiario, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setForeground(Color.WHITE);
        panel.add(lblCedula, gbc);
        
        gbc.gridx = 1;
        JTextField txtCedula = new JTextField(15);
        panel.add(txtCedula, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel lblBanco = new JLabel("Banco:");
        lblBanco.setForeground(Color.WHITE);
        panel.add(lblBanco, gbc);
        
        gbc.gridx = 1;
        String[] bancos = {"Banco de Venezuela", "Banesco", "Mercantil", "Provincial", "Bancaribe", "Otro"};
        JComboBox<String> comboBanco = new JComboBox<>(bancos);
        panel.add(comboBanco, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setForeground(Color.WHITE);
        panel.add(lblMonto, gbc);
        
        gbc.gridx = 1;
        JTextField txtMonto = new JTextField(15);
        panel.add(txtMonto, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel lblConcepto = new JLabel("Concepto:");
        lblConcepto.setForeground(Color.WHITE);
        panel.add(lblConcepto, gbc);
        
        gbc.gridx = 1;
        JTextField txtConcepto = new JTextField(15);
        panel.add(txtConcepto, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        
        JButton btnTransferir = new JButton("Realizar Transferencia");
        btnTransferir.setBackground(new Color(0, 120, 215));
        btnTransferir.setForeground(Color.WHITE);
        btnTransferir.setFocusPainted(false);
        btnTransferir.addActionListener(e -> {
            try {
                String cuenta = txtCuenta.getText().trim();
                String beneficiario = txtBeneficiario.getText().trim();
                String cedula = txtCedula.getText().trim();
                String montoStr = txtMonto.getText().trim();
                String concepto = txtConcepto.getText().trim();
                
                if (cuenta.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el número de cuenta", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (beneficiario.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el nombre del beneficiario", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (montoStr.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el monto", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                double monto = Double.parseDouble(montoStr);
                String descripcion = "Transferencia a " + beneficiario + " - " + concepto;
                
                int confirmacion = JOptionPane.showConfirmDialog(dialog,
                    "¿Confirmar transferencia de $" + String.format("%.2f", monto) + 
                    " a " + beneficiario + "?",
                    "Confirmar Transferencia",
                    JOptionPane.YES_NO_OPTION);
                
                if (confirmacion == JOptionPane.YES_OPTION) {
                    procesarTransaccionDebito(descripcion, monto);
                    dialog.dispose();
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Ingrese un monto válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panel.add(btnTransferir, gbc);
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void abrirPagarServicios() {
        JDialog dialog = new JDialog(this, "Pago de Servicios", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(60, 63, 65));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel lblTitulo = new JLabel("Pago de Servicios Públicos");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        panel.add(lblTitulo, gbc);
        
        String[] servicios = {"Luz (ENELVEN)", "Agua (HIDROLARA)", "Teléfono (CANTV)", "Internet (Inter)", "TV por Cable (NetUno)"};
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel lblServicio = new JLabel("Servicio:");
        lblServicio.setForeground(Color.WHITE);
        panel.add(lblServicio, gbc);
        
        gbc.gridx = 1;
        JComboBox<String> comboServicio = new JComboBox<>(servicios);
        panel.add(comboServicio, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel lblReferencia = new JLabel("Número de Referencia:");
        lblReferencia.setForeground(Color.WHITE);
        panel.add(lblReferencia, gbc);
        
        gbc.gridx = 1;
        JTextField txtReferencia = new JTextField(15);
        panel.add(txtReferencia, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setForeground(Color.WHITE);
        panel.add(lblMonto, gbc);
        
        gbc.gridx = 1;
        JTextField txtMonto = new JTextField(15);
        panel.add(txtMonto, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        
        JButton btnPagar = new JButton("Pagar Servicio");
        btnPagar.setBackground(new Color(0, 120, 215));
        btnPagar.setForeground(Color.WHITE);
        btnPagar.setFocusPainted(false);
        btnPagar.addActionListener(e -> {
            try {
                String referencia = txtReferencia.getText().trim();
                if (referencia.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el número de referencia", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                String montoStr = txtMonto.getText().trim();
                if (montoStr.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Ingrese el monto a pagar", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                double monto = Double.parseDouble(montoStr);
                String servicio = (String) comboServicio.getSelectedItem();
                String descripcion = "Pago " + servicio + " - Ref: " + referencia;
                
                int confirmacion = JOptionPane.showConfirmDialog(dialog,
                    "¿Confirmar pago de $" + String.format("%.2f", monto) + 
                    " por " + servicio + "?",
                    "Confirmar Pago",
                    JOptionPane.YES_NO_OPTION);
                
                if (confirmacion == JOptionPane.YES_OPTION) {
                    procesarTransaccionDebito(descripcion, monto);
                    dialog.dispose();
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Ingrese un monto válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panel.add(btnPagar, gbc);
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void abrirInformacionTarjeta() {
        JDialog dialog = new JDialog(this, "Información de Tarjeta", true);
        dialog.setLayout(new BorderLayout());
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(60, 63, 65));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Tarjeta de débito virtual
        JPanel tarjetaPanel = new JPanel();
        tarjetaPanel.setLayout(new BoxLayout(tarjetaPanel, BoxLayout.Y_AXIS));
        tarjetaPanel.setBackground(new Color(0, 100, 200));
        tarjetaPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 150, 255), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel lblTipo = new JLabel("TARJETA DE DÉBITO VISA");
        lblTipo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTipo.setForeground(Color.WHITE);
        lblTipo.setAlignmentX(CENTER_ALIGNMENT);
        
        JLabel lblBanco = new JLabel("BANCO DIGITAL");
        lblBanco.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblBanco.setForeground(new Color(220, 220, 220));
        lblBanco.setAlignmentX(CENTER_ALIGNMENT);
        
        // Crear un número de tarjeta formateado
        String numeroCuenta = usuario.getNumeroCuenta().replaceAll("[^0-9]", "");
        String numeroTarjeta = "**** **** **** " + (numeroCuenta.length() >= 4 ? 
                         numeroCuenta.substring(numeroCuenta.length() - 4) : "0000");
        
        JLabel lblNumero = new JLabel(numeroTarjeta);
        lblNumero.setFont(new Font("Courier New", Font.BOLD, 18));
        lblNumero.setForeground(Color.WHITE);
        lblNumero.setAlignmentX(CENTER_ALIGNMENT);
        
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        infoPanel.setBackground(new Color(0, 100, 200));
        
        JLabel lblTitular = new JLabel("Titular: " + usuario.getNombreCompleto());
        lblTitular.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTitular.setForeground(Color.WHITE);
        
        JLabel lblVencimiento = new JLabel("Vence: 12/28");
        lblVencimiento.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblVencimiento.setForeground(Color.WHITE);
        
        infoPanel.add(lblTitular);
        infoPanel.add(lblVencimiento);
        
        tarjetaPanel.add(lblTipo);
        tarjetaPanel.add(Box.createVerticalStrut(10));
        tarjetaPanel.add(lblBanco);
        tarjetaPanel.add(Box.createVerticalStrut(20));
        tarjetaPanel.add(lblNumero);
        tarjetaPanel.add(Box.createVerticalStrut(20));
        tarjetaPanel.add(infoPanel);
        
        // Información adicional
        JPanel infoAdicional = new JPanel(new GridLayout(0, 1, 10, 10));
        infoAdicional.setBackground(new Color(60, 63, 65));
        infoAdicional.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        String[] info = {
            "Estado: ACTIVA",
            "Límite diario: $5,000.00",
            "Transacciones hoy: 2",
            "Monto transado hoy: $150.00"
        };
        
        for (String texto : info) {
            JLabel lbl = new JLabel(texto);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            lbl.setForeground(Color.WHITE);
            infoAdicional.add(lbl);
        }
        
        JButton btnBloquear = new JButton("Bloquear Tarjeta");
        btnBloquear.setBackground(new Color(200, 50, 50));
        btnBloquear.setForeground(Color.WHITE);
        btnBloquear.setFocusPainted(false);
        btnBloquear.addActionListener(e -> {
            int respuesta = JOptionPane.showConfirmDialog(dialog, 
                "¿Está seguro de bloquear la tarjeta?\nEsta acción no se puede deshacer.", 
                "Confirmar Bloqueo", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (respuesta == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(dialog, 
                    "✅ Tarjeta bloqueada exitosamente\n\n" +
                    "La tarjeta ha sido bloqueada temporalmente.\n" +
                    "Para reactivarla, visite su sucursal más cercana.", 
                    "Tarjeta Bloqueada", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Cerrar el diálogo después del bloqueo
                dialog.dispose();
                
                // Mostrar mensaje en la ventana principal
                JOptionPane.showMessageDialog(MainFrame.this,
                    "Su tarjeta ha sido bloqueada exitosamente.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        // Botón para cerrar sin bloquear
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBackground(new Color(100, 100, 100));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(e -> dialog.dispose());
        
        panel.add(tarjetaPanel, BorderLayout.CENTER);
        panel.add(infoAdicional, BorderLayout.SOUTH);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(60, 63, 65));
        buttonPanel.add(btnCerrar);
        buttonPanel.add(btnBloquear);
        
        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setSize(400, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}