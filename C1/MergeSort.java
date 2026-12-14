package C1;

import java.util.Scanner;

public class MergeSort {

    // merges two subarrays of arr[]
    // first subaray is arr[1..m]
    // second subarray is arr[m+1..r]
    void merge(int arr[], int l, int m, int r){
        // find sizes of two subarrays to be merged
        int n1 = m -l +1;
        int n2 = r-m;

        //create temp arrays
        int L[] = new int[n1];
        int R[] = new int[n2];

        // copy data to temp arrays
        for (int i=0; i<n1; ++i)
            L[i] = arr[l + i];
        for (int j = 0; j< n2; ++j)
            R[j] = arr[m + 1 + j];

        // merge the temp arays
        int i = 0; j = 0;
        int k = l;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // copy remaining elements of L[] if any
        while(i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // copy remaiming elements of R[] if any
        while (j < n2){
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // main function that sorts arr[l...r] using merge()

    void sort (int arr[], int l, int r){
        if (l < r){
            
            // find the middle point
            int m = l + (r-1)/2;

            // sort first and second halves 
            sort(arr, l , m);
            sort(arr, m+1, r);

            // merge the sorted halves
            merge(arr, l, m, r);
        }
    }

    // a utility function to print array of size n 
    static void printArray(int arr[]){
        int n = arr.length;
        for (int i = 0; i < n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String args[]) {
        // create a scanner to read input from the user
        Scanner scn = new Scanner(System.in);

        // prompt the user to iput the number of elements
        System.out.print("Enter the numbr of elements in the array: ");
        int n = scn.nextInt();

        // create an array of size n
        int[] arr = new int[n];

        // prompt the user to input the elements of the array
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i<n; ++i){
            arr[i] = scn.nextInt(); // read each element
        }

        // create an instance of mergesort
        MergeSort ob = new MergeSort();

        // call the ort method to sort the array
        ob.sort(arr, 0, arr.length -1);

        // print the sorted array
        System.out.println("Sorted array: ");
        printArray(arr);
    }
}