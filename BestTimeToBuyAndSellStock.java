public class BestTimeToBuyAndSellStock {
    /*
     * Function is intended to calculate the max profit one can make by buying and selling the stock at optimal prices.
     * Only one but and sell can take place.
     * Input constraint : Positive Integer prices are expected in the input price array.
     */
    public static int getMaxProfit(int[] price){
        int max = 0;
        int buy = 0, sell = 0;
        for(int val : price){
            if(val < buy){
                buy = val;
            }
            if(val > sell){
                sell = val;
            }
            max = Math.max(max, sell-buy);
        }
        return max;
    }
}
