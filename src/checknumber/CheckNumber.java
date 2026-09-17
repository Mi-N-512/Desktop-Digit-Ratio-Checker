/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package checknumber;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CheckNumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
                String numSt = JOptionPane.showInputDialog ("Enter a 4 digit number");
         int num1 = Integer.parseInt("" + numSt.charAt(0));
         int num2 = Integer.parseInt("" + numSt.charAt(1));
         int num3 = Integer.parseInt("" + numSt.charAt(2));
         int num4 = Integer.parseInt("" + numSt.charAt(3));
         if (num1/num2 == num3/num4)
            System.out.println("The number is valid"); 
         else
            System.out.println("The number is invalid"); 
    }
    
}
