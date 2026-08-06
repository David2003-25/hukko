package com.hukko.arma.implement;

import com.hukko.arma.Arma;

public class Espada implements Arma{

    private String nombre;
    private String calidad;
    private int daño;
    private int critico;
    private int probCritico;
    private int penetracion;

    @Override
    public int calcularDaño(int dañoPersonaje, int armadura) {
        int dañoReal = this.daño + dañoPersonaje;
        return (Math.random()*100 < probCritico) ? (dañoReal * critico) - (armadura - penetracion) : dañoReal - (armadura - penetracion);
    }
    
    //Getter 

    public String getNombre() {
        return nombre;
    }

    public String getCalidad() {
        return calidad;
    }
}
