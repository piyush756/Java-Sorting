import java.util.*;
class BubbleSort {
    public static void PrintArray(int a[]) {
        for(int i=0;i<a.length;i++) {
            System.out.print(a[i]+ " ");
        }
    }
    public static void main(String args[]) {
        int array[] = {7,8,3,1,2};
        //bubble sort : 
        for(int i=0;i<array.length-1;i++) {
            for(int j=0;j<array.length-1-i;j++) {
                //swap : 
                if(array[j]>array[j+1]) {
                    int temp = array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }PrintArray(array);
    }
}//time complexities = O(n^2);