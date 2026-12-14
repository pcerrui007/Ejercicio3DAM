/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3.relaciongit;

/**
 *
 * @author localuser-equipo
 */
public class FichaJugador {
    private String nombreReal;
    private String nickname;
    private String juegoFavorito;
    private int nivelExperiencia; // Del 1 al 100

    public FichaJugador(String nombreReal, String nickname, String juegoFavorito, int nivelExperiencia) {
        this.nombreReal = nombreReal;
        this.nickname = nickname;
        this.juegoFavorito = juegoFavorito;
        this.nivelExperiencia = nivelExperiencia;
    }

    public void presentarJugador() {
        String rango = (nivelExperiencia >= 50) ? "Veterano" : "Novato";
        
        System.out.println("=========================================");
        System.out.println("  TARJETA DE COMPETIDOR - TORNEO 1º DAM");
        System.out.println("=========================================");
        System.out.println("Jugador   : " + nombreReal + " (\"" + nickname + "\")");
        System.out.println("Juego Top : " + juegoFavorito);
        System.out.println("Nivel     : " + nivelExperiencia + "/100 [" + rango + "]");
        System.out.println("=========================================\n");
    }
}
