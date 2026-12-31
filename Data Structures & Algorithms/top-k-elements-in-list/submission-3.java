class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,List<Integer>> map=new HashMap<>();


        for(int i=0;i<nums.length;i++){
            int key=nums[i];

            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }

            map.get(key).add(nums[i]);
        }
        int[] frequency = new int[map.size()];
        int[] keys = new int[map.size()];

        int index = 0;

        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            keys[index] = entry.getKey();
            frequency[index] = entry.getValue().size();
            index++;
        }
        int result[] =new int[k];
        for (int j = 0; j < k; j++) {
             int maxIndex = 0;

            for (int i = 1; i < frequency.length; i++) {
                if (frequency[i] > frequency[maxIndex]) {
                    maxIndex = i;
                }
            }

            result[j] = keys[maxIndex];
            frequency[maxIndex] = -1;
        }
        return result;
    }
}
