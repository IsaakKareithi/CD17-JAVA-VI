package C2;

import java.util.Scanner;

public class StringFun {
    
    public static void main(String[] args){
        // create a scanner object to read input from the user
        Scanner scn = new Scanner(System.in);

        // ask the user to input the size of the string
        System.out.print("Enter the number of characters: ");
        int n = scn.nextInt();

        // read the string characters as a single input 
        System.out.print("Enter the string: ");
        scn.nextLine(); //consume the new Line character left of by newInt
        String original = scn.nextLine();

        // display the original string
        System.out.println("Original String: " + original);

        // reverse the string using StringBuilder
        String reverse = new StringBuilder(original).reverse().toString();

        // display the reversed string
        System.out.println("Reversed String: "+ reverse);

        // Display the concatenated string
        System.out.println("Concatenated String: "+ original+ " <-> "+ reverse );
    }
}
