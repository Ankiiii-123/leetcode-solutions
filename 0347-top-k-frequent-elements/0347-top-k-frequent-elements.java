class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequencies
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Convert HashMap entries into a list
        List<Map.Entry<Integer, Integer>> list =
            new ArrayList<>(map.entrySet());

        // Step 3: Sort by descending frequency
        list.sort((a, b) -> b.getValue() - a.getValue());

        // Step 4: Create the answer array
        int[] ans = new int[k];

        // Step 5: Retrieve top k elements
        for (int i = 0; i < k; i++) {
            ans[i] = list.get(i).getKey();
        }

        return ans;
    }
}