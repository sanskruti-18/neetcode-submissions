class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int i = 0;
        int j = 1;
        int maxP = 0;
        while(j<n) {
            if(prices[j]>prices[i]) {
                int profit = prices[j]-prices[i];
                maxP = Math.max(profit,maxP);
            }
            else i = j;
            j++;
        }
        return maxP;
    }
}
