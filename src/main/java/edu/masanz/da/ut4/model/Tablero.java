package edu.masanz.da.ut4.model;

import edu.masanz.da.ut4.Utils.Utils;

public class Tablero {

   private int anchura;
   private int altura;
   private String nombreJugador;
   private Barco barco1, barco2, barco3;


    public Tablero(int anchura, int altura, String nombreJugador) {
        this.anchura = anchura;
        this.altura = altura;
        this.nombreJugador = nombreJugador;
    }

    public boolean sePuedeColocar(Barco barco){

        if (Utils.ALTURA_TABLERO<= barco.getFila() && 0 > barco.getFila() && Utils.ANCHURA_TABLERO <= barco.getColumna() && 0> barco.getColumna()){
            return true;
        }
        return false;
    }

    public boolean hayColision(Barco barco1, Barco barco2){

        if (barco1.getFila() == barco2.getFila() || barco1.getColumna() == barco2.getColumna()){
            return true;
        }
        return false;

    }


    public boolean colocarBarco(Barco barco){

        if (sePuedeColocar(barco)){

            if (barco1 == null){
                this.barco1 = barco;
            } else if (barco2 == null) {
                this.barco2 = barco;
            }else if (barco3 == null){
                this.barco3 = barco;
            }else {
                System.out.println("No se pueden colocar mas barcos");
            }

            if (barco1 !=null){
                if (!hayColision(barco1,barco)){
                    return true;
                }
            }

            if (barco2 !=null){
                if (!hayColision(barco2, barco)){
                    return true;
                }
            }

            if (barco3!=null){
                if (!hayColision(barco3, barco)){
                    return true;
                }
            }
        }

        return false;
    }
}
