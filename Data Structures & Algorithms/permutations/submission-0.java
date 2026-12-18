class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        getPermutations(nums, res, new ArrayList<Integer>());
        return res;
    }

    private void getPermutations(int[] nums, List<List<Integer>> res, List<Integer> list) {
        if (list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (!list.contains(num)) {
                list.add(num);
                getPermutations(nums, res, list);
                list.remove(list.size() - 1);
            }
        }
    }
}
