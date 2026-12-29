class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>res=new ArrayList<>();
        int el1=Integer.MIN_VALUE,el2=Integer.MIN_VALUE;
        int count1=0,count2=0;
        for(int i=0;i<nums.length;i++){
            
            if(count1==0 && nums[i]!=el2){
                count1+=1;
                el1=nums[i];
            }
            else if(count2==0 && nums[i]!=el1){
                count2++;
                el2=nums[i];
            }
            else if(nums[i]==el1){
                count1++;
            }
            else if(nums[i]==el2){
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        int c1=0,c2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==el1){
                c1++;

            }
            if(nums[i]==el2){
                c2++;
            }
        }
        int mini=(int)(nums.length/3);
        if(c1>mini){
            res.add(el1);
        }
        if(c2>mini){
            res.add(el2);
        }
        Collections.sort(res);
        return res;
    }
}