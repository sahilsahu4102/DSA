// class StockSpanner {
//     Stack<int[]> s;

//     public StockSpanner() {
//         s = new Stack<>();
//     }
    
//     public int next(int price) {
//         int ans = 1;
//         while (!s.isEmpty() && s.peek()[0] <= price) {
//             ans += s.pop()[1];
//         }
//         s.push(new int[]{price, ans});
//         return ans;
//     }
// }

class StockSpanner {
    private final int[] prices = new int[10001];
    private final int[] spans = new int[10001];
    private int idx = -1;

    public StockSpanner() {}

    public int next(int price) {
        int span = 1;
        while (idx >= 0 && prices[idx] <= price) {
            span += spans[idx--];
        }
        prices[++idx] = price;
        spans[idx] = span;
        return span;
    }
}