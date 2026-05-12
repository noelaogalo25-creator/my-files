import java.util.scanner;
public class Binary Search Array {
    public static int binarysearch(int arr[], int n, int x){
        int low =0;
        int high = n - 1;
        while(low <= high){
        int mid =(low = high)/ 2;
        if (arr[mid]==x)
            return mid;
        if (arr[mid] < x)
            low = mid + 1;
        else
            high = mid - 1;
    }
        return -1;
    }
    public static void main(String[]args){
        Scanner input = new
            Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = input.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements in sorted order:");
        for(int i = 0; i< n; i++){
            arr[i] = input.nextInt();
            System.out.print("Enter element to search: ");
            int x = input.nextInt();
            int result = binarysearch(arr, n, x);
            if (result == -1)
                System.out. println("Element not found");
            else
            System.out.println("Element found at index: " + result);
        }
    }
        }
        
                
    
    