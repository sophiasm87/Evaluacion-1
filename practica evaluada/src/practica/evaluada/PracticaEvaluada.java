/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica.evaluada;

import javax.swing.JOptionPane;

/**
 *
 * @author sophi
 */
public class PracticaEvaluada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    String nombre = JOptionPane.showInputDialog("Digite su nombre"); 
    String apellido = JOptionPane.showInputDialog("Digite su apellido"); 
    String lectura = JOptionPane.showInputDialog("Digite su salario"); 
    
//    // deducciones 
    double sem = salario * 0.0925 ; 
    double ivm = salario * 0.0508 ; 
    double asociacion = salario * 0.025;
    
    // Impuesto por tramos 
    double impuesto = 0
          if (salario > 922000 && salario <= 1352000) {
           impuesto = (salario - 922000) * 0.10;
           else if (salario > 13520000 && salario <= 2373000)
           impuesto = (1352000 - 922000)* 0.10 
   
          
   
    
    
}
