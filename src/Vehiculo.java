/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author franc
 */
public class Vehiculo {
    // Atributos
    private String marca;
    private String color;

    // Constructores
    public Vehiculo(String marca, String color) {
        this.marca = marca;
        this.color = color;
    }

    // Clase que ira cambiando con el override
    public String mostrarInfo(){
        return "Marca: " + marca + "\nColor: " + color;
    }
    
    // Getters and Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    
    
}
