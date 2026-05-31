/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

/**
 *
 * @author ivany
 */
public class Usuario {

    private String nombre;
    private String usuario;
    private String contrasenia;
    private String correo;
    private int cedula;

    public Usuario() {
    }

    public Usuario(String nombreIn, String usuarioIn, String contraseniaIn, String correoIn, int cedulaIn) {
        this.nombre = nombreIn;
   
        this.usuario = usuarioIn;
        this.contrasenia = contraseniaIn;
        this.correo = correoIn;
        this.cedula = cedulaIn;

    }

    // Getters
    public String getNombre() {
        return nombre;
    }

  

    public String getUsuario() {
        return usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public String getCorreo() {
        return correo;
    }

    public int getCedula() {
        return cedula;
    }

// Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

 

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

// ToString
    @Override
    public String toString() {
        return "Usuario{"
                + "nombre=" + nombre
                + ", usuario=" + usuario
                + ", contrasenia=" + contrasenia
                + ", correo=" + correo
                + ", cedula=" + cedula
                + '}';
    }

}
