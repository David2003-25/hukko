package com.hukko.entidad;

public interface Entidad {

    public void recibirDaño(int daño);
    public void movimiento(int dx, int dy);
    public int atacar(int armadura);

}
