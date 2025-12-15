/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author franc
 */
public class Moto extends Vehiculo {
    // Atributos
    private int cilindrada;

    // Constructor
    public Moto(String marca, String color, int cilindrada) {
        super(marca, color);
        this.cilindrada = cilindrada;
    }

    
    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + "\nCilindrada: " + cilindrada + " cc\n--- Tipo: Moto ---";
    }

    // Getter y Setter
    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
}
