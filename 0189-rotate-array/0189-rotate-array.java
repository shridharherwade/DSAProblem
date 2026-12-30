class Solution {
    public void rotate(int[] nums, int k) {
        int n =nums.length;
        int[] arr=new int[n];

        k = k % n;
        for(int i = 0;i<nums.length;i++){
            int numindex=(i+k)%n;
            arr[numindex]=nums[i];

            
            }
            for(int i =0;i<arr.length;i++){
                nums[i]=arr[i];
            }
        }
        
    
    }
