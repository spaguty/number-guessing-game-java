import java.util.Scanner;
import java.util.Random;
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();


        System.out.println("Welcome to the Number Guessing Game!");
        int a = random.nextInt(1,101); // Generates a random number between 1 and 100
        int attempts = 0;
        int b = scanner.nextInt();
        while (b!=a){
            if (b<a){
                System.out.println("The number is higher than your guess. Try again.");
            } else {
                System.out.println("The number is lower than your guess. Try again.");
            }
            attempts++;
            b = scanner.nextInt();
    
        }
                     System.out.println("Congratulations! You've guessed the number " + a + " in " + attempts + " attempts.");

          scanner.close();
          }
          
         
        }