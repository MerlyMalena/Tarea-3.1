/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.proyectos.tareas;

/**
 *
 * @author Merly
 */

// - Debe agregar 4 atributos.
//- Debe agregar 4 métodos.
//- Debe aplicar encapsulación (Atributos privados y agregar setters y getters)
//
//- Debe imprimir el nombre de la clase en el constructor. (“Constructor de AutoMóvil”)
public class AutoMovil {
    private String color;
    private String marca;
    private String modelo;
    private int año;

    /**
 * Constructor de AutoMovil
 * Inicializa los atributos con los valores proporcionados.
 *
 * @param color Color del automovil
 * @param marca Marca del automovil
 * @param modelo Modelo del automovil
 * @param año Año del automovil
 * ...
 */
      public AutoMovil(String color, String marca, String modelo, int año)
    {
        
        this.color=color;
        this.marca= marca;
        this.modelo=modelo;
        this.año=año;
        System.out.println("Constructor de AutoMovil\n");
        
    }
    
    /**
    * Establece el valor del atributo color.
    *
    * @return el nuevo valor de color
    */
    public void setColor (String color){
    this.color=color;
    }
    /**
    * Establece el valor del atributo marca.
    *
    * @return el nuevo valor de marca
    */
    public void setMarca (String marca){
        this.marca=marca;
    }
    /**
    * Establece el valor del atributo modelo.
    *
    * @return el nuevo valor de modelo
    */
    
    public void setModelo (String modelo){
    this.modelo=modelo;
    }
    /**
    * Establece el valor del atributo año.
    *
    * @return el nuevo valor de año
    */
    
    public void setAño (int año){
    this.año=año;
    }
    
    /**
    * Obtiene el valor del atributo color.
    *
    * @return el valor actual de color
    */

     public String getColor(){
        return this.color;
    }
    
    /**
    * Obtiene el valor del atributo marca.
    *
    * @return el valor actual de marca
    */
     
      public String getMarca(){
        return this.marca;
    }
      
    /**
    * Obtiene el valor del atributo modelo.
    *
    * @return el valor actual de modelo
    */
     
     public String getModelo(){
         return this.modelo;
    }
     
    /**
    * Obtiene el valor del atributo año.
    *
    * @return el valor actual de año
    */
     
     public int getAño(){
        return this.año;
    }
     
    // Métodos
     
     
    /**
    * Método de encender el automovil.
    * Imprime un mensaje indicando que el automovil se está encendiendo
    */
    public void encender(){
        System.out.println("El auto se esta encendiendo...");
    }
    
    /**
    * Método de apagar el automovil.
    * Imprime un mensaje indicando que el automovil se está apagando.
    */
    
    public void apagar (){
        System.out.println("El auto se esta apagando...");
    }
    
    /**
    * Método para frenar el automovil.
    * Imprime un mensaje indicando que el automovil está frenando.
    */
    
    public void frenar(){
        System.out.println("El auto esta frenando");
    }
    
    /**
    * Método para acelerar el automovil.
    * Imprime un mensaje indicando que el automovil está acelerando.
    */
    
    public void acelerar(){
        System.out.println("El auto esta acelerando");
    }
    
    /**
    * Método para mostrar la información obtenida del automovil.
    * Imprime los datos que se tienen actualmente del automovil
    */
    
    public void mostrarDatos(){
        System.out.println("El color del auto es: "+ getColor());
        System.out.println("La marca del auto es: "+ getMarca());
        System.out.println("El modelo del auto es: "+ getModelo());
        System.out.println("El año del auto es: "+ getAño());
    }
     
}

