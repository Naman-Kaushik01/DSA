class Solution {
    public boolean canAliceWin(int n) {
        int remove = 10;
        boolean isAliceTurn = true;

        while (true) {
            if (n < remove) {
                return !isAliceTurn;
            }
            n -= remove;
            remove--;
            isAliceTurn = !isAliceTurn;
        }
    }
}