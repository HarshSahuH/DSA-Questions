class Solution {
    public void backTrack(int[] nums, int start, List<List<Integer>> ans, List<Integer> curr) {

        //add empty list
        ans.add(new ArrayList<>(curr));

        for (int i = start; i < nums.length; i++) {
            //Choose
            curr.add(nums[i]);

            //Explore
            backTrack(nums, i + 1, ans, curr);

            //backTrack
            curr.remove(curr.size() - 1);
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        backTrack(nums, 0, ans, new ArrayList<>());

        return ans;
    }
}