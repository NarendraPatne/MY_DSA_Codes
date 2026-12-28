public class Slide1{
    public static int maxSubarraySum(int[] arr, int k) {
        // Code here
        int i=0,j=0;
        int sum=0;
        int max=Integer.MIN_VALUE;
        while(j<arr.length)
        {
            sum+=arr[j];
            if(j-i+1<k)
            {
                j++;
            }else if(j-i+1==k)
            {
                max=Math.max(max,sum);
                sum=sum-arr[i];
                i++;
                j++;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int arr[]={1, 4, 2, 10, 23, 3, 1, 0, 20};
        System.out.println(maxSubarraySum(arr,4));
    }
}