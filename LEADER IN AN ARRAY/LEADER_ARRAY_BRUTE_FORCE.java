import java.util.*;
class Main {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        //-------------------------user input--------------------------------//
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) 
        {
            nums[i] = sc.nextInt();
        }
        // If any element to the right is greater, nums[i] is NOT a leader
        //----------------------------------main code----------------------//
        System.out.println("Leaders in the array:");
        for (int i = 0; i < nums.length; i++) {
            boolean isLeader = true;
            for (int j = i + 1; j < nums.length; j++) 
            {
                if (nums[j] > nums[i])  
                {
                    isLeader = false;
                    break;
                }
            }
            if (isLeader) 
            {
                System.out.print(nums[i] + " ");
            }
        }
        sc.close();
    }
}
