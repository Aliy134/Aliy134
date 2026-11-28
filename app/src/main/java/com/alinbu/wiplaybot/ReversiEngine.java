package com.alinbu.wiplaybot;

public class ReversiEngine {

    public static int[][] board = new int[8][8];

    public static boolean valid(int r, int c, int player) {
        if (r < 0 || r >= 8 || c < 0 || c >= 8)
            return false;

        if (board[r][c] != 0)
            return false;

        int opponent = -player;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;

                int x = r + dr;
                int y = c + dc;

                if (x < 0 || x >= 8 || y < 0 || y >= 8)
                    continue;

                if (board[x][y] != opponent) continue;

                while (x >= 0 && x < 8 && y >= 0 && y < 8) {
                    x += dr;
                    y += dc;

                    if (x < 0 || x >= 8 || y < 0 || y >= 8)
                        break;

                    if (board[x][y] == player)
                        return true;

                    if (board[x][y] == 0)
                        break;
                }
            }
        }
        return false;
    }

    public static int[] bestMove(int player) {
        int[] best = {-1, -1};
        int bestScore = -999;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if (!valid(r, c, player)) continue;

                int score = 0;

                if ((r == 0 || r == 7) &&
                    (c == 0 || c == 7)) score += 100;

                if (r == 0 || r == 7 ||
                    c == 0 || c == 7) score += 10;

                if (score > bestScore) {
                    bestScore = score;
                    best[0] = r;
                    best[1] = c;
                }
            }
        }
        return best;
    }
}
