class Solution {
    public int minimumBuckets(String ham) {
        int n = ham.length(), ans = 0;

        for (int i = 0; i<n; i++) {
            if (ham.charAt(i) == 'H') {
                if (i+1 < n && ham.charAt(i+1) == '.') {
                    ans++;
                    i += 2;
                } else if (i-1 >= 0 && ham.charAt(i-1) == '.') {
                    ans++;
                } else {
                    return -1;
                }
            }
        }

        return ans;
    }
}