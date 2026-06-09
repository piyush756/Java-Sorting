import java.util.*;
class InsertionSort {
    public static void PrintArray(int a[]) {
        for(int i=0;i<a.length;i++) {
            System.out.print(a[i]+ " ");
        }
    }
    public static void main(String args[]) {
        int array[] = {7,8,3,1,2};
        //inserting sort : 
        for(int i=1;i<array.length;i++) {
            int current = array[i];
            int j=i-1;
            while(j>=0 && current<array[j]) {
                array[j+1]=array[j];
                j--;
            }//placement : 
            array[j+1]=current;
            
        }
        PrintArray(array);
    }
}//time complexities = O(n^2);