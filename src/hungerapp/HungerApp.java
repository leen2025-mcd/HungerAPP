/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;

/**
 *
 * @author RC_Student_lab
 */
import java.util.Scanner;
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Hi, What is your name?");
        String name = sc.nextLine();
        
        System.out.println("HI," + name + "What is your favourite meal?");
        
        String favMeal = sc.nextLine();
        
        //Priming input => gains us entry inside the loop
        System.out.println(name + "are you hungry");
        String hungry = sc.nextLine().toLowerCase();
        
        while(hungry.equals("Yes")){
            System.out.println("You can tske another bite of " + favMeal);
            
            System.out.println(name + "are you still hungry? ");
            hungry = sc.nextLine().toLowerCase();
            //end of first while
            
            while(!hungry.equalsIgnoreCase("Yes") && !hungry.equalsIgnoreCase("No")){
                System.out.println("Please select either YES or NO");
                System.out.println("You can take another bite of " + favMeal);
                
  
                System.out.println(name + "are you hungry");
                hungry = sc.nextLine().toLowerCase();
            }
            
        }
        
        System.out.println("You are now full");

        
    }
    
}
