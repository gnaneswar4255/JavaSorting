public class InsertionSort {
// printing the array
    public static void PrintArray(int[] arr){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int arr[] = {7, 9, 2, 3, 1};
        int n= arr.length;

 //insertion sort
       for(int i=1; i<n; i++) {
           int current = arr[i];
           int j = i - 1;
               while(j >= 0 && arr[j] > current) {
                   //Keep swapping
                   arr[j+1] = arr[j];
                   j--;
               }
           arr[j+1] = current;
       }

        PrintArray(arr);
    }
}