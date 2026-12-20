/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3.relaciongit;

/**
 *
 * @author Carlos
 */
public class PersonaCarlos {
    private String nombre;
    private int edad;
    private String ciudad;
    
    public PersonaCarlos () {
        this.nombre = "";
        this.edad = 0;
        this.ciudad = "";
       
    }
        
    public PersonaCarlos(String nombre, int edad, String ciudad) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
    }
    
    public String getnombre() {
        return nombre;
    }
    public void setnombre(String nombre) {
        this.nombre = nombre;
    }
    public int getedad() {
        return edad;
    }
    public void setedad(int edad){
        this.edad = edad;
    }
    public String getciudad(){
        return ciudad;
    }
    public void setciudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public String toString() {
        return "Código completado por " + nombre + "- Edad: " + edad + "-Ciudad: " + ciudad;
    }
}
