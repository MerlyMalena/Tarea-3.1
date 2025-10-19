/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.proyectos.tareas;

/**
 *
 * @author Merly
 */
public class HondaCivic extends AutoMovil {
    
       /**
 * Constructor de HondaCivic con atributos heredados de la clase AutoMovil.
 * Estableciendo la marca como "Honda" y el modelo como "Civic".
 *
 * @param color Color del automovil
 * @param año Año del automovil
 */
  public HondaCivic(String color, int año){
      super (color, "Honda", "Civic", año);
      System.out.println("Constructor de HondaCivic");
  }
  
  
  /**
 * Sobreescribe el método encender de AutoMovil
 * Imprime un mensaje indicando que el automovil Honda Civic se está encendiendo.
 */
  @Override 
  public void encender(){
      System.out.println("El automovil Honda Civic esta encendiendo rapidamente...");
  }
   /**
 * Sobreescribe el método acelerar de AutoMovil
 * Imprime un mensaje indicando que el automovil Honda Civic está acelerando a 45 km/h.
 */
  @Override 
  public void acelerar(){
      System.out.println("El automovil Honda Civic esta acelerando a 45 km/h.");
  }
}
