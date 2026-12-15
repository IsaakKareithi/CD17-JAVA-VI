package C2;

import java.util.Scanner;
import java.util.Arrays;

public class checkAnagram {

    // function to check whether two strings are anagrams of each other 
    static boolean areAnagram(char[] str1, char[] str2){
        // get length of both strings 
        int n1 = str1.length;
        int n2 = str2.length;

        // if length of both strings is npt the same, they cannot be anagrams
        if (n1 != n2)
            return false;

        // sort both strings
        Arrays.sort(str1);
        Arrays.sort(str2);

        // compare sorted strings
        for (int i =0; i< n1; i++){
            if (str1[i] != str2[i])
                return false;
        }
        return true; // if all characters math they are anagrams
    }

    public static void main(String[] args){
        // create a Scnner object to read input from the user
        Scanner scn = new Scanner(System.in);

        // ask the user to input the first string
        System.out.println("Enter the first string: ");
        String input1 = scn.nextLine();

        // ask the user to input the second string
        System.out.println("Enter the second string: ");
        String input2 = scn.nextLine();

        // convert the strnigs to character arrays
        char[] str1 = input1.toCharArray();
        char[] str2 = input2.toCharArray();

        // check if the Strings are anagrams of each other
        if (areAnagram(str1, str2))
            System.out.println("The two strings are anagrams of each other");
        else
            System.out.println("The two strings are not anagrams of each other");
    }
    
}
