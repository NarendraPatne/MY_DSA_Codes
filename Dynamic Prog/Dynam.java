public class Dynam{
    // Dynamic Programming: Overlapping subproblems that are repeated we store their results
    // Fibonacci : Memoization (Recursion) main problemm is broken down into subproblems
    static int fibonacci(int n,int dp[])
    {
        if(n<=1)
        {
            return n;
        }
        if(dp[n]!=-1)
        {
            return dp[n];
        }
        return dp[n]=fibonacci(n-1,dp)+fibonacci(n-2,dp);
    }
    // Fibonacci: Tabulation (Iteration)
    // bottom up : base case to main solution (store the results for each subproblem)
    static void fibonacciT(int n)
    {
        int dp[]=new int[n+1];
        dp[0]=0;dp[1]=1;
        for(int i=2;i<=n;i++)
        {
            dp[i]=dp[i-1]+dp[i-2];
        }
        System.out.println(dp[n]);
    }
    // Space Optimization: Reducing the space complexity as per the possiblity
    // we need only the prev 2 subproblems for next ans so we store only prev 2 not other thats how we optimize space complexity
    static void fibonacciSO(int n)
    {
        int prev=1,prev2=0;
        for(int i=2;i<=n;i++)
        {
            int curr=prev+prev2;
            prev2=prev;
            prev=curr;
        }
        System.out.println(prev);
    }
    public static void main(String[] args) {
        System.out.println(fibonacci(7,new int[]{-1,-1,-1,-1,-1,-1,-1,-1}));
        fibonacciT(5);
        fibonacciSO(5);
    }
}