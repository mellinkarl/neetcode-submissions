class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        unordered_map<int, int> seen;
        for (int i = 0; i < nums.size(); i++) {
            if (seen.contains(nums[i])) {
                return {seen.find(nums[i])->second, i};
            }
            seen[target - nums[i]] = i;
        }
        return {};
    }
};
