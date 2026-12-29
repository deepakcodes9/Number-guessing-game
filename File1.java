package Intership_program;

import java.util.Scanner;

public class File1 {

    public static void Numberguess(int number , Scanner sc) {


        int  attempts = 0;
        boolean flag = false;

        while (attempts < 7 && flag == false) {

            System.out.print("Choose a number between 1 and 100 : ");
            int choice = sc.nextInt();

            while (choice < 1 || choice > 100) {
                System.out.println("Invalid number ! enter a number between 1 and 100");
                choice = sc.nextInt();

            }

            attempts ++;

            if (choice == number) {
                System.out.println("your guess is matches");
                System.out.println("you the guessed successfully the number in " + attempts + " attempts");
                flag = true;

            }
            else if(choice < number) {
                System.out.println("your number is less than the required number");
            }
            else {
                System.out.println("your number is greater than the required number");

            }

            if( !flag) {
                System.out.println("remaining attempts " + (7 - attempts));
            }

        }

        if(!flag) {
            System.out.println("you have reached the maximum number of attempts");
            System.out.println("the correct number is " + number);

        }



    }

   public static void main(String[] args) {

       System.out.println("Welcome to Number Guessing Game!");
       System.out.println("guess the number in 7 attempts");

       Scanner sc = new Scanner(System.in);

       int number = (int) (Math.random()*100) + 1;

       Numberguess(number , sc);

       System.out.println("Enter 1 if you want to play again or anything if you want to exit..");
       int play = sc.nextInt();

       while ( play == 1) {

           number = (int) (Math.random()*100) + 1;

           Numberguess(number , sc);

           System.out.println("Enter 1 if you want to play again or anything if you want to exit..");
            play = sc.nextInt();
       }

       System.out.println("program end..");

   }
}
