/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

/**
 *
 * @author Fabri el duro
 */
public class Estudiante {

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) 
    {
        if(nota >=0 && nota<=20)
        {
             this.nota = nota;
        }
        else
        {
            System.out.println("Valor negativo");
        }
    }
    
    private String nombre;
    private int nota;
    
    public int dato(int a)
    {
        return a;
    }
}
