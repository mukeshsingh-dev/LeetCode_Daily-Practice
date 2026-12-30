class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        final int MAX = 1500;

        int[] cnt = new int[MAX + 1];
        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            cnt[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // multiples[f] = number of items whose factor is divisible by f
        int[] multiples = new int[MAX + 1];
        for (int f = 1; f <= MAX; f++) {
            if (cnt[f] == 0) continue;
            for (int m = f; m <= MAX; m += f) {
                multiples[f] += cnt[m];
            }
        }

        int[] dp = new int[budget + 1];
        for (int[] item : items) {
            int price = item[1];
            int value = multiples[item[0]]; // itself (1) + free copies (others)
            for (int b = budget; b >= price; b--) {
                dp[b] = Math.max(dp[b], dp[b - price] + value);
            }
        }

        int best = 0;
        for (int b = 0; b <= budget; b++) {
            best = Math.max(best, dp[b] + (budget - b) / minPrice);
        }
        return best;
    }
}