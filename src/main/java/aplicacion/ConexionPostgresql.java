package aplicacion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ConexionPostgresql {

    private Connection conexion;
    private String usuario;
    private String contrasenia;
    private static ConexionPostgresql instancia = null;

    //jdbc:postgresql://localhost:5432/nombre_de_tu_base_de_datos
    private ConexionPostgresql(String usuario, String clave) {
        this.usuario = usuario;
        this.contrasenia = clave;

    }

    //Patron dde diseño SInGLETON
    public static ConexionPostgresql getInstancia(String usuario, String clave) {
        if (instancia == null) {
            instancia = new ConexionPostgresql(usuario, clave);
        }

        return instancia;

    }

    public void EstablecerConexion(String host, int puerto, String baseDatos) {
        String uri = String.format("jdbc:postgresql://%s:%s/%s", host, puerto, baseDatos);
        try {
            this.conexion = DriverManager.getConnection(uri, this.usuario, this.contrasenia);
            System.out.println("Se establecio correctamente la conexion");

        } catch (SQLException e) {
            System.out.println("Error al establecer la conexion: " + e.getMessage());
        }
    }

    public void registrarUsuario(String nombre, String usuario, String contrasenia, String correo, int cedula) {
        try {
            PreparedStatement registro = conexion.prepareStatement("INSERT INTO usuarios (nombre, usuario, contrasenia, correo, cedula) VALUES (?,?,?,?,?)");
            registro.setString(1, nombre);
            registro.setString(2, usuario);
            registro.setString(3, contrasenia);
            registro.setString(4, correo);
            registro.setInt(5, cedula);

            registro.execute();

        } catch (SQLException e) {
            {
                System.out.println("Error al registar usuario: " + e.getMessage());
            }

        }
    }

    public Usuario login(String usuarioIngresado, String contraseniaIngresada) {
        
      
        try {
            PreparedStatement leer = conexion.prepareStatement("SELECT * FROM usuarios WHERE usuario = ? AND contrasenia = ?");
            leer.setString(1, usuarioIngresado);
            leer.setString(2, contraseniaIngresada);

            ResultSet resultado = leer.executeQuery();

            if (resultado.next()) {

                return new Usuario(
                        resultado.getString("nombre"),
                        resultado.getString("usuario"),
                        resultado.getString("contrasenia"),
                        resultado.getString("correo"),
                        resultado.getInt("cedula")
                );

            }
            return null;

        } catch (SQLException e) {
            System.out.println("Error al leer los datos: " + e.getMessage());
            return null;

        }
    }

    public void cargarUsuariosAdministrador(JTable modelo) {
        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("Nombre");
        tabla.addColumn("Usuario");
        tabla.addColumn("Correo");
        tabla.addColumn("Contraseña");
        tabla.addColumn("Cedula");

        try {
            PreparedStatement cargar = conexion.prepareStatement("SELECT * FROM usuarios");
            ResultSet resultado = cargar.executeQuery();
            while (resultado.next()) {
                tabla.addRow(new Object[]
                {
                   resultado.getString("nombre"),
                   resultado.getString("usuario"),
                   resultado.getString("correo"),
                   resultado.getString("contrasenia"),
                   resultado.getInt("cedula")
                }); 
            }
            

        } catch (SQLException e) {
             System.out.println("Error al cargar la tabla");
        }
        
                  modelo.setModel(tabla);

     
    }

}
