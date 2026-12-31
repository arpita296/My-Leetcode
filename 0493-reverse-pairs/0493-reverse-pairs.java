import java.util.*;
class Solution {
    public int countreverse(int[]arr,int left,int mid,int right){
        int cnt=0;
        int i=left;
        
        int j=mid+1;
        for(int p=left;p<=mid;p++){
            
            while(j<=right && (long)arr[p]>2L*arr[j]){
                j++;
                
                
            }
            cnt+=(j-(mid+1));
            
        }
        return cnt;
    }
    // Merges two sorted ranges into the original array.
    private void merge(int[] arr, int left, int mid, int right) {
        List<Integer> temp = new ArrayList<>();
        int i=left,j=mid+1;
        int cnt=0;
        

    // Compare both ranges until one becomes empty.
        while (i<=mid && j<=right) {
            // Take from left on equality to keep sorting stable.
            if (arr[i]<=arr[j]) {
                temp.add(arr[i]);
                i++;
            } 
            else {
                temp.add(arr[j]);
                j++;
            }
        }
        while(j<=right){
            temp.add(arr[j]);
            j++;
        }
        while(i<=mid){
            temp.add(arr[i]);
            i++;
        }
        for(int p=left;p<=right;p++){
            arr[p] = temp.get(p-left);
        }
       
    }
    // Divides the range and merges both sorted halves.
    private int mergeSortHelper(int[] arr, int left, int right) {
        // A range of zero or one value is already sorted.
        int cnt=0;
        if (left >= right) {
            return 0 ;
        }
        int mid = left + (right - left) / 2;
        // Sort left half before merging.
        cnt+=mergeSortHelper(arr, left, mid);
        // Sort right half before merging.
        cnt+=mergeSortHelper(arr, mid + 1, right);
         // Merge both sorted halves.
        cnt+=countreverse(arr,left,mid,right);
        merge(arr, left, mid, right);
        return cnt;
        
    }
    public int reversePairs(int[] nums) {
        int n=nums.length;
        return mergeSortHelper(nums, 0, n-1);
        
    }
}