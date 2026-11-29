class Solution {
    public int numRookCaptures(char[][] board) {
        int row = 0;
        int col = 0;
        int count = 0;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == 'R') {
                    row = i;
                    col = j;
                }
            }
        }

        int[][] dir = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        for (int[] d : dir) {
            int r = row + d[0];
            int c = col + d[1];

            while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                if (board[r][c] == 'B') {
                    break;
                }
                if (board[r][c] == 'p') {
                    count++;
                    break;
                }
                r += d[0];
                c += d[1];
            }
        }
        return count;
    }
}