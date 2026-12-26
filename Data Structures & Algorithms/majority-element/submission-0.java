class Solution {
    public int majorityElement(int[] nums) {
        Arrays.sort(nums);
        Map<Integer,List<Integer>> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){

                int key=nums[i];
                if(!map.containsKey(key)){
                    map.put(key,new ArrayList<>());
                }

                map.get(key).add(nums[i]);

        }

        int maxKey = -1;
        int maxSize = 0;

for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {

    if (entry.getValue().size() > maxSize) {
        maxSize = entry.getValue().size();
        maxKey = entry.getKey();
    }
}
        return maxKey;   
        
    }
}