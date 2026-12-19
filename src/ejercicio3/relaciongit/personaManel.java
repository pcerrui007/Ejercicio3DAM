/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3.relaciongit;

/**
 *
 * @author manel
 */
public class personaManel {
    private String nombre;
    private int edad;
    private String ciudad;
    
    public personaManel(){
        nombre = "";
        edad = 0;
        ciudad = "";
    }
    public personaManel(String nombre, String ciudad, int edad){
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.edad = edad;
    }
    public String getNombre(){
        return nombre;
    }
    public String getCiudad(){
        return ciudad;
    }
    public int getEdad(){
        return edad;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
    }    
    public void setEdad(int edad){
        this.edad = edad;
    }
    
}
