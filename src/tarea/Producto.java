/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

/**
 *
 * @author Fabri el duro
 */
public class Producto {

    public Producto(String codigo, String nombre, Double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }
    
    public String codigo;
    public String nombre;
    public Double precio;
    
    public void MostrarDatos()
    {
        System.out.println(this.codigo);
        System.out.println(this.nombre);
        System.out.println(this.precio);
        
    }
    
    
    
    
}
