
public class LongestCommonSubsequence {
	public static void main(String[] args) {
        String str1 = "abcdaf";
        String str2 = "acbcf";
        
        int lcs = findLCS(str1, str2);
        
        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("Longest Common Subsequence: " + lcs);
        
    }
    
    public static int findLCS(String str1, String str2) {
        int m = str1.length();
        int n = str2.length();
        
        // Create a table to store lengths of LCS for all subproblems
        int[][] dp = new int[m + 1][n + 1];
        
        // Build dp[][] in bottom-up fashion
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                } else if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
           
        }
        return dp[str1.length()][str2.length()];
        
        

}
}
