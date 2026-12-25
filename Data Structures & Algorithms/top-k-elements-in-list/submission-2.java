class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }   

        ArrayList<int[]> arr = new ArrayList<>();
        for (Map.Entry<Integer, Integer> ent : map.entrySet()) {
            arr.add(new int[] { ent.getValue(), ent.getKey() });
        }
        arr.sort((a, b) -> b[0] - a[0]);

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = arr.get(i)[1];
        }

        return res;
    }
}
