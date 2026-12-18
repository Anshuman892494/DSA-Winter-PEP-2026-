public class BuyAndSellStock {
    // Input: price = {7, 1, 5, 3, 4, 6}
    // Output: 5 (buy at 1 and sell at 6)

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) {
            return 0;
        }

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                int profit = prices[i] - minPrice;
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] price = { 7, 2, 5, 3, 1, 6 };
        System.out.println("Max Profit: " + maxProfit(price));
    }
}
