package com.hukko.entidad.implement;

import com.hukko.arma.Arma;
import com.hukko.entidad.Entidad;

public class Personaje implements Entidad{

    private String nombre;
    private char sexo;
    private int vida;
    private int daño;
    private int armadura;
    private double velocidad;
    private int nivel;
    private int cantidad_exp;
    private String profesion;
    private String habilidad;
    private Arma arma;
    private int x,y;

    @Override
    public void movimiento(int dx, int dy) {
        x += dx;
        y += dy;
    }

    @Override
    public int atacar(int armadura) {
        return this.arma != null ? this.arma.calcularDaño(this.daño, armadura): this.daño;
    }

    @Override
    public void recibirDaño(int daño) {
        this.vida = Math.max(0, this.vida - daño);
    }

    public void asignarArma(Arma arma){
        this.arma = arma;
    }

    public int ExpRequerida(){
        return 100*(this.nivel*this.nivel);
    }

    public void actNivelExp(int expEnemy) {
        this.cantidad_exp+=expEnemy;
        while (this.cantidad_exp >= ExpRequerida()) {
            int expReq= ExpRequerida();
            this.nivel+=1;
            this.cantidad_exp -= expReq;
        }
    }


    //Getter

    public int getVida() {
        return vida;
    }

    public int getNivel() {
        return nivel;
    }

    public int getCantidad_exp() {
        return cantidad_exp;
    }

    public String getProfesion() {
        return profesion;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public Arma getArma() {
        return arma;
    }

    //Getter y Setter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    
    
}
