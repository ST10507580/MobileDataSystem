/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mobiledatasystem;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class MobileDataSystem {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double CurrentAirtime;
        double PurchaseDataBundle;
        
        System.out.print("Enter the Current Airtime: R");
        CurrentAirtime = input.nextDouble();
        
        System.out.print("Enter the Bundle you want to Buy: R");
        PurchaseDataBundle = input.nextDouble();
        
        String Result;
        double RemainingBalance;
        double Bonus;
        
        if (CurrentAirtime <=0) {
          System.out.println("Invalid balance");
        }
        
        if (CurrentAirtime >= PurchaseDataBundle ) {
            //if (RemainingBalance >= 50){
          
            RemainingBalance = CurrentAirtime - PurchaseDataBundle;
            
            
            System.out.println("Purchase Successful");
            System.out.println("Remaining Balance :R" + RemainingBalance);
            
            //nested if calculation
            if (RemainingBalance >= 50){
            
            } else {
                System.out.println("You Qualify for a bonus");
            }
            
             
            
       
            if (CurrentAirtime < PurchaseDataBundle) {
             System.out.println("Insufficient Funds");
            }
        }
             
           
            
            
            
       
        
       
    }
}
      
   

        
        
        
        
      
  


