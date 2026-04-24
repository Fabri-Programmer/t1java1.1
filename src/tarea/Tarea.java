/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea;

import java.util.Scanner;

/**
 *
 * @author Fabri el duro
 */
public class Tarea {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
      Libro h = new Libro();
      Estudiante a = new Estudiante();
      Scanner r = new Scanner(System.in);
      igv l = new igv();
      /*
      double a, mostrar;
      System.out.println("Ingresa valor: ");
      a= r.nextDouble();
      mostrar =  (Math.pow(a, 2) * Math.PI);
      System.out.println(mostrar);
    
      
      
      if(a.dato(5) == 0 % 2)
      {
          System.out.println("Par");
      }
      else
      {
          System.out.print("impar");
      }
      
      
      System.out.println(h.titulo());
      System.out.println(l.CalcularIgv(50));
      
      
      String al;
     System.out.println("Frase:" );
      al = r.nextLine();
      
      System.out.println(al.length());
      System.out.println(al.toUpperCase());

      
      
      
      
      double hj;
      hj = (Math.random() * 100);
      if(hj > 50)
      {
         System.out.println("Mayor");
      }
      else
      {
       System.out.println("menor");
      }
       */
      
      int k;
      
      System.out.println("Ingresa valor: ");
      k = r.nextInt();
        
      switch(k)
      {
          case 1: System.out.println("Saludar"); break;
          case 2: System.out.println("despedirse"); break;
          case 3: System.out.println("salir"); break;
      }
      
    }
    
}
