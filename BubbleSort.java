public class BubbleSort {
    //printing the array
    public static void PrintArray(int[] arr){
    int n=arr.length;
    for(int i=0; i<n; i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
}
    public static void main(String[] args){
        int[] arr = {7,8,3,1,2};
        int n = arr.length;
        // Bubble Sort Algorithm
        for(int i=0;i<n-1;i++){
            for(int j=0; j<n-i-1; j++){
                if(arr[j] > arr[j+1]){
                    // swap arr[j] and arr[j+1]
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        //printing the sorted array
        PrintArray(arr);
    }
}
