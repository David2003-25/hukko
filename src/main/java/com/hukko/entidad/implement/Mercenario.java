package com.hukko.entidad.implement;

import com.hukko.entidad.Entidad;

public class Mercenario implements Entidad{

    private int vida;
    private int nivel;
    private int ataque;
    private int armadura;
    private int dañoCritico;
    private int probCritico;
    private int cantExperiencia;
    private int penetracion;
    private int x, y;
    

    //Arreglar la logica de armadura y penetracion 
    //penetracion y armadura juegan un papel clave en recibir daño
    @Override
    public void recibirDaño(int daño) {
        this.vida -= daño - armadura;
    }

    @Override
    public void movimiento(int dx, int dy) {
        this.x = dx;
        this.y = dy;
    }

    @Override
    public int atacar(int armadura) {
        return (Math.random()*100> this.probCritico)? this.ataque * this.dañoCritico: this.ataque;
    }
    
}
