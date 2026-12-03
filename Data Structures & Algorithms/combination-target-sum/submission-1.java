class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), target, res);
        return res;
    }

    private void backtrack(
        int[] nums, int index, List<Integer> path, int target, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(path));
        } else if (target < 0) {
            return;
        } else {
            for (int i = index; i < nums.length; i++) {
                path.add(nums[i]);
                backtrack(nums, i, path, target - nums[i], res);
                path.remove(path.size() - 1);
            }
        }
    }
}
