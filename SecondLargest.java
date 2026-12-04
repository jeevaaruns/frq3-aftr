
import java.util.Scanner;

public class SecondLargest
{
    int SecondLargestNum(int arr[])
    {
        if(arr.length < 2)
        {
            return -1;
        }

        int largest = arr[0];
        int second = -1;

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                second = largest;
                largest = arr[i];
            }
            else if(arr[i] > second && arr[i] != largest)
            {
                second = arr[i];
            }
        }

        return second;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        SecondLargest obj = new SecondLargest();

        System.out.println("Second largest number = "+ obj.SecondLargestNum(arr));
    }
}
