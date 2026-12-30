// class Solution {
//     public int monotoneIncreasingDigits(int n) {
//         char[] a = String.valueOf(n).toCharArray();
//         int m = a.length;
//         for (int i = a.length - 1; i > 0; i--) {
//             if (a[i] < a[i - 1]) {
//                 a[i - 1]--;
//                 m = i;
//             }
//         }
//         for (int i = m; i < a.length; i++) a[i] = '9';
//         return Integer.parseInt(new String(a));
//     }
// }

class Solution {
    public int monotoneIncreasingDigits(int n) {
        char[] chars = String.valueOf(n).toCharArray();
        int len = chars.length;
        int mark = len;
        
        for (int i = len - 1; i > 0; i--) {
            if (chars[i - 1] > chars[i]) {
                chars[i - 1]--;
                mark = i;
            }
        }
        
        for (int i = mark; i < len; i++) {
            chars[i] = '9';
        }
        
        return Integer.parseInt(new String(chars));
    }
}