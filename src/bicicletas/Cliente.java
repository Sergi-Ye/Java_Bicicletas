/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bicicletas;
import java.util.ArrayList;

/**
 *
 * @author Sergi
 */
public class Cliente {
    
    private String nombre;
    private String dni;
    private ArrayList<Alquiler> alquiler = new ArrayList<>();

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public ArrayList<Alquiler> getAlquiler() {
        return alquiler;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setAlquiler(ArrayList<Alquiler> alquiler) {
        this.alquiler = alquiler;
    }
    
    @Override
    public String toString() {
        return "\nNombre: " + nombre + "\nDni: " + dni + "\nAlquiler:\n" + alquiler.toString();
    }
    
}
