public class SelectionSort {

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

        // selection sort
        for(int i = 0; i < n - 1; i++){
            int smallest = i;
             for(int j = i + 1; j < n; j++){
                if(arr[smallest] > arr[j]){  
                    smallest = j;
                }
            }
            //swapping
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }

        PrintArray(arr);
    }
}