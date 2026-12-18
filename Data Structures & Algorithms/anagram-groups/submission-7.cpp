class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        map<vector<int>, vector<string>> mp;
        for (string& s : strs) {
            vector<int> counts(26);
            for (char c : s) {
                int char_idx = c - 'a';
                counts[char_idx] += 1;
            }
            mp[counts].push_back(s);
        }
        vector<vector<string>> anagrams;
        for (auto& [key, val] : mp) {
            anagrams.push_back(val);
        }
        return anagrams;
    }
};
