package sistemabancario;

import java.util.ArrayList;
import java.util.Date;

public class Usuario {
    private String nombre;
    private String apellido;
    private String cedula;
    private String usuario;
    private String contrasena;
    private String numeroCuenta;
    private double saldo;
    private ArrayList<Transaccion> transacciones;
    
    public Usuario(String nombre, String apellido, String cedula, String usuario, 
                   String contrasena, String numeroCuenta) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 1000.00; // Saldo inicial
        this.transacciones = new ArrayList<>();
        
        // Transacciones iniciales
        transacciones.add(new Transaccion("Depósito inicial", 1000.00, "CREDITO", new Date()));
    }
    
    // Getters y Setters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public String getCedula() { return cedula; }
    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
    public ArrayList<Transaccion> getTransacciones() { return transacciones; }
    
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    public void agregarTransaccion(Transaccion transaccion) {
        transacciones.add(0, transaccion); // Agregar al inicio
        if (transacciones.size() > 10) {
            transacciones.remove(transacciones.size() - 1); // Mantener solo las últimas 10
        }
    }
}

class Transaccion {
    private String descripcion;
    private double monto;
    private String tipo;
    private Date fecha;
    
    public Transaccion(String descripcion, double monto, String tipo, Date fecha) {
        this.descripcion = descripcion;
        this.monto = monto;
        this.tipo = tipo;
        this.fecha = fecha;
    }
    
    // Getters
    public String getDescripcion() { return descripcion; }
    public double getMonto() { return monto; }
    public String getTipo() { return tipo; }
    public Date getFecha() { return fecha; }
    
    public String getFormatoMonto() {
        return tipo.equals("CREDITO") ? "+$" + String.format("%.2f", monto) : "-$" + String.format("%.2f", monto);
    }
}