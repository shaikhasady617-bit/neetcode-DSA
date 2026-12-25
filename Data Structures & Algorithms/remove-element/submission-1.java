class Solution {
    public int removeElement(int[] nums, int val) {
          Arrays.sort(nums);
        
            int k=nums.length;
            for(int j=0;j<k;j++){
                
                if(nums[j]==val){
                    int i=j;
                    while(i<k-1){
                        nums[i]=nums[i+1];
                        i++;
                    }
                 k--;
                 j--;   
                    
                }
            }        
         return k;
    }
}