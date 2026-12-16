package C3;

import java.util.Scanner;
import java.util.*;

public class CountFrequencyArray {

    public static void main(String[] args){

        // take input from the user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String str = new sc.nextLine();
        int[] freq = new int[str.length()]; // frequency array to store the frequency of each character

        // convert the given string into character array
        char str1[] = str.toCharArray();

        // lloop through each character in the string
        for (int i = 0; i < str.length(); i++){
            freq[i] = 1;

            // compare with subsequent characters
            for (int j = i+1; j< str.length(); j++){
                if (str1[i] == str1[j]) // if the characters are the same 
                freq[i]++;
            }
        }

        // display the characters and their corresponding frequency
        System.out.println("Frequencies of the characters in the string are as below: ");
        System.out.println("Characters frequencies");

        // loop through and display the frequencies
        for (int i = 0; i < freq.length; i++){
            if (str1[i] != '&' && str1[i] != '0') // skip spaces and already processed characters

                System.out.println(str1[i] + " " + freq[i]);
        }

    }
}