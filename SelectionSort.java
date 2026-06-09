import java.util.*;
class SelectionSort {
    public static void PrintArray(int a[]) {
        for(int i=0;i<a.length;i++) {
            System.out.print(a[i]+ " ");
        }
    }
    public static void main(String args[]) {
        int array[] = {7,8,3,1,2};
        //selection sort : 
        for(int i=0;i<array.length-1;i++) {
            int small = i;
            for(int j=i+1;j<array.length;j++) {
                if(array[small] > array[j]) {
                    small = j;
                }
            }//swap : 
            int temp = array[small];
            array[small]=array[i];
            array[i]= temp;
            
        }
        PrintArray(array);
    }
}//time complexities = O(n^2);