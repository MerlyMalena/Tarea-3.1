/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.proyectos.tareas;

/**
 *
 * @author Merly
 */
public class Main {
    public static void main(String[] args) {
        AutoMovil automovil1 = new AutoMovil("Verde","Toyota","Highlander",2015);
        HondaCivic hondacivic1= new HondaCivic("Rojo",2023);
        
        System.out.println("\n");
        automovil1.mostrarDatos();
        System.out.println("\n");
        
        automovil1.encender();
        automovil1.acelerar();
        automovil1.frenar();
        automovil1.apagar();
        System.out.println("\n");
        
        // HondaCivic
        
        hondacivic1.mostrarDatos();
        System.out.println("\n");
         
        hondacivic1.encender();
        hondacivic1.acelerar();
        
        
    }
}
