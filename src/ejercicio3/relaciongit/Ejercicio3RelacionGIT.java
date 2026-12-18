/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3.relaciongit;

/**
 *
 * @author localuser-equipo
 */
public class Ejercicio3RelacionGIT {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Cargando participantes del Torneo DAM...\n");

        // Ficha de ejemplo del profesor (NO MODIFICAR)
        FichaJugador profe = new FichaJugador("Profesor DAM", "MasterCode", "Age of Empires II", 85);
        profe.presentarJugador();

        // =========================================================================
        // TODO (TAREA DEL ALUMNO):
        // 1. Cambia a TU PROPIA RAMA (tarea-tunombre-tuapellido) antes de escribir.
        // 2. Instancia un objeto 'FichaJugador' con tu nombre real, tu nick gamer,
        //    tu videojuego favorito y tu nivel del 1 al 100.
        // 3. Llama al método .presentarJugador() para mostrar tu tarjeta en consola.
        // =========================================================================
        
        // Escribe tu código aquí debajo:    
        PersonaJesus alumno = new PersonaJesus("Jesús" , 20 , "Obeilar" );
        
        System.out.println("Codigo completado por: " + alumno.obtenerNombre()
                + " Edad: " + alumno.obtenerEdad() 
                + " Ciudad: " + alumno.obtenerCiudad());
        FichaJugador jesus = new FichaJugador("Jesús" , "" , "Hollow Knight: Silksong" , 85);
        jesus.presentarJugador();
    }
}
