class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        long minPrice = Long.MAX_VALUE;
        for (int[] item : items) {
            cnt[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // multiples[f] = number of items whose factor is divisible by f
        int[] multiples = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (cnt[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                multiples[f] += cnt[m];
            }
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long total = 0;
        for (int[] item : items) {
            long price = item[1];
            if (price >= 2 * minPrice || price > remaining) break;

            long take = Math.min(multiples[item[0]] - 1, remaining / price);
            total += 2 * take;
            remaining -= take * price;
        }

        total += remaining / minPrice;
        return (int) total;
    }
}