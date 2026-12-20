class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int max = 0;
        for(int l=0; l<prices.length-1; l++){
            for(int r=l+1; r<prices.length; r++){
                if(prices[r]>prices[l]){
                    profit = prices[r] - prices[l];
                }
                if(max<profit){
                    max = profit;
                }
            }
        }
        return max;
    }
}
