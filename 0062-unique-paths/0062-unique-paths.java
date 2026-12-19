class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        // last column: only one way (keep moving down)
        for (int i = 0; i < m; i++) {
            dp[i][n - 1] = 1;
        }
        // last row: only one way (keep moving right)
        for (int j = 0; j < n; j++) {
            dp[m - 1][j] = 1;
        }
        // remaining cells
        for (int i = m - 2; i >= 0; i--) {
            for (int j = n - 2; j >= 0; j--) {
                dp[i][j] = dp[i][j + 1] + dp[i + 1][j];
            }
        }
        return dp[0][0];
    }
}