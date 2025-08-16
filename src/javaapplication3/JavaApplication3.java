/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;

import java.util.Scanner;

/**
 *
 * @author adona
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner sc = new Scanner(System.in);
        int n, cont1 = 0, cont2 = 0;
        double sueldo, total = 0;
        
        System.out.print("Cantidad de empleados: ");
        n = sc.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Sueldo del empleado " + i + ": Q");
            sueldo = sc.nextDouble();
            
            if (sueldo >= 100 && sueldo <= 300)
            {
                cont1++;
            }
            if (sueldo > 300) 
            {
                    cont2++;
            }
            
            total += sueldo;
        }
        
        System.out.println("Entre Q100 y Q300: " + cont1);
        System.out.println("Más de Q300: " + cont2);
        System.out.println("Total en sueldos: Q" + total);
    }
    
}
