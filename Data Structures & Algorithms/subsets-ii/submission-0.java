class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        getSubsets(nums, res, new ArrayList<Integer>(), 0);
        return res;
    }

    private void getSubsets(int[] nums, List<List<Integer>> res, List<Integer> list, int idx) {

            res.add(new ArrayList<>(list));

        for (int i=idx; i<nums.length; i++) {
            if(i>idx && nums[i] == nums[i-1]){
                continue;
            }
            list.add(nums[i]);
            getSubsets(nums, res, list, i+1);
            list.removeLast();
        }
    }
}
