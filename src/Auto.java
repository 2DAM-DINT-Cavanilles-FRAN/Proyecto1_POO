/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author franc
 */
public class Auto extends Vehiculo {
    // Atributos
    private String tipoCombustible;

    // Constructor
    public Auto(String marca, String color, String tipoCombustible) {
        super(marca, color);
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public String mostrarInfo(){
        System.out.println("Mi primera vez en github");
        return super.mostrarInfo() + "\nTipo de combustible: " + tipoCombustible + "\n--- Tipo: Auto ---";
    }
    
    // Getters and Setters
    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    } 
}
