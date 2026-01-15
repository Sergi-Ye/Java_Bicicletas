/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bicicletas;

/**
 *
 * @author Sergi
 */
public class Alquiler {
    
    private Bicicleta bicicleta;
    private int horas;
    private double precio;

    public Alquiler(Bicicleta bicicleta, int horas, double precio) {
        this.bicicleta = bicicleta;
        this.horas = horas;
        this.precio = precio;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public int getHoras() {
        return horas;
    }

    public double getPrecio() {
        return precio;
    }

    public void setBicicleta(Bicicleta bicicleta) {
        this.bicicleta = bicicleta;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return "Alquiler{" + bicicleta.getId() + ", horas=" + horas + ", precio=" + precio + '}';
    }
   
}
