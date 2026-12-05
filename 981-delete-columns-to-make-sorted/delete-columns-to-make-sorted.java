class Solution {
    public int minDeletionSize(String[] str) {
        int rows = str.length;
        int cols = str[0].length();

        int count = 0;
        for (int i = 0; i < cols; i++) {
            for (int j = 1; j < rows; j++) {

                if (str[j].charAt(i) < str[j - 1].charAt(i)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}