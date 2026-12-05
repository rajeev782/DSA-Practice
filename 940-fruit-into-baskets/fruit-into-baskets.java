import java.util.HashMap;
import java.util.Map;

class Solution {
    int ans = 0;

    void solve(int[] arr, HashMap<Integer, Integer> hs, int start, int idx) {
        if (idx >= arr.length) {
            return;
        }

        int current = arr[idx];

        if (!hs.containsKey(current)) {
            // Shrink window from the left until at most 1 distinct type remains
            while (hs.size() >= 2 && start < idx) {
                int leftVal = arr[start];
                int updatedCount = hs.get(leftVal) - 1;
                if (updatedCount == 0) {
                    hs.remove(leftVal);
                } else {
                    hs.put(leftVal, updatedCount);
                }
                start++;
            }
        }

        hs.put(current, hs.getOrDefault(current, 0) + 1);

        int locAns = 0;
        for (Map.Entry<Integer, Integer> entry : hs.entrySet()) {
            locAns += entry.getValue();
        }
        ans = Math.max(ans, locAns);

        solve(arr, hs, start, idx + 1);
    }

    public int totalFruit(int[] fruits) {
        ans = 0; // Reset before each call
        if (fruits == null || fruits.length == 0) {
            return 0;
        }

        HashMap<Integer, Integer> hs = new HashMap<>();

        // Seed first element
        hs.put(fruits[0], 1);
        ans = Math.max(ans, 1);

        if (fruits.length == 1) {
            return ans;
        }

        // Seed second element
        hs.put(fruits[1], hs.getOrDefault(fruits[1], 0) + 1);
        int initialCount = 0;
        for (Map.Entry<Integer, Integer> entry : hs.entrySet()) {
            initialCount += entry.getValue();
        }
        ans = Math.max(ans, initialCount);

        // Continue from index 2 with window start at 0
        solve(fruits, hs, 0, 2);

        return ans;
    }
}