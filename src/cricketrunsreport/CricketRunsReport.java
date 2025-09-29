/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cricketrunsreport;

import java.util.Scanner;
public class CricketRunsReport {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //Stadium names
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderes"};
        
        //Batsman names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villers"};
        
        //Creating a 2D array
        int[][] runs = new int[3][3];
        
        //Inputs runs for each batsman at each stadium
        System.out.println("CRICKET RUNS APPLICATION");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println("Stadium: " + stadiums[i]);
            for (int j = 0; j < batsmen.length; j++){
            
            System.out.println("Enter runs for" + batsmen[j] + ": ");
            runs[i][j] = scanner.nextInt();
            
            }
            System.out.println();

        }
        
        //Displaying the report
        
        System.out.println("\n===HIGHEST RUNS SCORED PER STADIUM REPORT===");
        System.out.println("=============================================");
        
        //Printing the header
        System.out.printf("%-15s %-18s %-18s %-18s%n", "STADIUM", "JACQUES KALLIS", "HASHIM AMLA", "AB DE VILLIERS");
        System.out.println("------------------------------------------------------------------------------");
        
        //Variable creation to tracket the highest stadium
        
        int maxStadiumRuns = 0;
        String highestStadium = "";
        
        //Printing each Stadiums data
        for (int i=0; i < stadiums.length; i++) {
        System.out.printf("%-15s", stadiums[i]);
        
        int stadiumTotal = 0;
        for (int j = 0; j < batsmen.length; j++) {
            System.out.printf("%-18d", runs[i][j]);
            stadiumTotal += runs[i][j];
        }
            System.out.println();
            
         //Checking if the stadium has the most runs
         if (stadiumTotal > maxStadiumRuns) {
             maxStadiumRuns = stadiumTotal;
             highestStadium = stadiums[i];
         }
       
    }
        System.out.println("----------------------------------------");
        
        //Display and calculation of total runs per batsman
        
                System.out.printf("%-15s", "TOTAL");
        for (int j = 0; j < batsmen.length; j++) {
            int batsmanTotal = 0;
            for (int i = 0; i < stadiums.length; i++) {
                batsmanTotal += runs[i][j];
            }
            System.out.printf("%-18d", batsmanTotal);
        }
        System.out.println("\n");
        
        //Displaying stadium with the most runs
        System.out.println("===================================");
        System.out.println("STADIUM WITH MOST RUNS: " + highestStadium);
        System.out.println("TOTAL RUNS AT " + highestStadium.toUpperCase() + ": " + maxStadiumRuns);
        System.out.println("====================================");

        

    }
    
}
