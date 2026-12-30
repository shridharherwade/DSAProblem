class Solution {
    public int missingNumber(int[] nums) {
        // missing array
       long n = nums.length;
       long sum=n*(n+1)/2;
       long sum1=0;
        for(int i =0;i<n;i++){
            sum1+=nums[i];
            

        }
        return (int) (sum-sum1);


        }
        
    }
