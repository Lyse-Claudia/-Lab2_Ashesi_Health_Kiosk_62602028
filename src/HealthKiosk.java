//Name of Project: Ashesi Health Kiosk
//Author: Lyse Claudia Irera
//Date: 9/28/2025
//Purpose: Prototype of the Ashesi University’s Health Center's “self-service intake kiosk".


import java.util.Scanner;

//Task 0 :
public class HealthKiosk {
    public static void main(String[] args) {
        System.out.println("Welcome to the Ashesi Health Center");
        Scanner input = new Scanner(System.in);

        System.out.println("Please, enter Service Code(P/L/T/C): ");
        char code = input.nextLine().charAt(0);


        switch (Character.toUpperCase(code)){
            case 'P': System.out.println("Go to: Pharmacy Desk"); break;
            case 'L': System.out.println("Go to: Lab Desk"); break;
            case 'T': System.out.println("Go to: Triage Desk"); break;
            case 'C': System.out.println("Go to: Counseling Desk"); break;
            default: System.out.println("Invalid service code");

        }
        //Task 2

        //Mini Health Metric
        int metric = 0;

        if (Character.toUpperCase(code)== 'T'){
            System.out.print("Health metric: enter 1 for BMI, 2 for Dosage round up, or 3 for Simple trig helper");
            byte option = input.nextByte();
            if (option == 1){
                System.out.println("Enter weight(kg): ");
                double weight = input.nextDouble();
                System.out.println("Enter height(m): ");
                double height = input.nextDouble();
                double bmi = weight/Math.pow(height,2);
                System.out.println("BMI: "+Math.round(bmi*10)/10.0);
                metric = (int) Math.round(bmi);

                if (bmi<18.5)
                    System.out.println("Category: Underweight");
                else if (bmi<=24.9)
                    System.out.println("Category: Normal");
                else if (bmi<= 29.9)
                    System.out.println("Category: Overweight");
                else
                    System.out.println("Category: Obese");

            }
            else if(option == 2){
                System.out.println("Enter the required dosage(mg): ");
                double dosage = input.nextDouble();
                int tablets = (int)Math.ceil(dosage/250);
                System.out.println("You will get "+tablets+" tablets.");
                metric = tablets;
            }
            else if (option == 3){
                System.out.println("Enter an angle in degrees: ");
                double degrees = input.nextDouble();
                double angle = Math.toRadians(degrees);
                double sine = Math.round(Math.sin(angle)*1000)/1000.0;
                double cosine = Math.round(Math.cos(angle)*1000)/1000.0;
                System.out.println("The sine of the angle is "+sine+ " and the cosine is "+cosine);
                metric = (int)sine;


            }
        }

        //Task 3

        //Generate random first characcter and the four numbers
        char letter = (char) (65+Math.random()*26);
        byte firstNum = (byte)(3+Math.random()*7);
        byte secondNum = (byte)(3+Math.random()*7);
        byte thirdNum = (byte)(3+Math.random()*7);
        byte fourthNum = (byte)(3+Math.random()*7);

        String shortID = letter+""+firstNum+secondNum+thirdNum+fourthNum;
        System.out.println("Your ID is: "+ shortID);
        input.nextLine();

        //Validation of ID
        if (shortID.length() == 5){
            if (Character.isLetter(shortID.charAt(0))){
                if (Character.isDigit(shortID.charAt(1)) && Character.isDigit(shortID.charAt(2)) &&
                        Character.isDigit(shortID.charAt(3)) && Character.isDigit(shortID.charAt(4))){
                    System.out.println("ID OK");
                } else {
                    System.out.println("Invalid: Last four must be digits");
                }

            } else {
                System.out.println("Invalid: First char must be a letter");
            }
        } else {
            System.out.println("Invalid length");
        }
        //Task 4

        System.out.println("Enter your name: ");
        String name = input.nextLine();
        char base = Character.toUpperCase(name.charAt(0));
        char shifted = (char)('A'+(base-'A'+2)%26);
        String lastTwo = shortID.substring(3);
        // the metrics are supposed to come from task 2, and task 2 runs if the user came for Triage
        //Therefore if it is a different service, the final code will have 0 as metric( from the initialization)
        //if the user chose option 3 ( sine and cosine), I used sine for metric
        String finalCode = shifted+lastTwo+"-"+metric;

        System.out.println("Name: "+name);
        System.out.println("Base code: " + base);
        System.out.println("Shifted letter of base code: "+shifted);
        System.out.println("Last two characters from ID: "+lastTwo);
        System.out.println("Final Code: "+finalCode);

        //Task 5

        if (Character.toUpperCase(code) == 'P'){
            System.out.println("Summary: PHARMACY| ID="+shortID+" |Code= "+finalCode);
        }
        else if (Character.toUpperCase(code) == 'T'){
            System.out.println("Summary: TRIAGE| ID="+shortID+" |Code= "+finalCode);
        }
        if (Character.toUpperCase(code) == 'L'){
            System.out.println("Summary: LAB| ID="+shortID+" |Code= "+finalCode);
        }
        else if (Character.toUpperCase(code) == 'C'){
            System.out.println("Summary: COUNSELING| ID="+shortID+" |Code= "+finalCode);
        }


    }
}
