/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3.relaciongit;

/**
 *
 * @author Nicolas
 */
public class PersonaNicolas {
    private String nombre;
    private int edad;
    private String ciudad;
    
    public PersonaNicolas(){
        nombre = "Nicolás";
        edad = 19;
        ciudad = "Granada";
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public String getCiudad(){
        return ciudad;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
    }
    
    public void setCiudad(String ciudad){
        this.ciudad = ciudad;
    }
}
