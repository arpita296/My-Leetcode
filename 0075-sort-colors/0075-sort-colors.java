class Solution {
    public void sortColors(int[] nums) {
        
        int n=nums.length;
        int low=0,mid=0,high=n-1;
        for(int i=0;i<n;i++){
            while(mid<=high){
                if(nums[mid]==0){
                    //swap mid,low
                    int temp=nums[low];
                    nums[low]=nums[mid];
                    nums[mid]=temp;
                    mid++;
                    low++;
                }
                else if(nums[mid]==1){
                    mid++;
                }
                else if(nums[mid]==2){
                    //swap mid,high
                    int temp=nums[mid];
                    nums[mid]=nums[high];
                    nums[high]=temp;
                    high--;
                }
            }

        }
        

    }
}