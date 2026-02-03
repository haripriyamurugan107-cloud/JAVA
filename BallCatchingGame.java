import java.util.*;

public class BallCatchingGame {

    static int width = 20;
    static int playerPos = width / 2;
    static int ballPos;
    static int score = 0;
    static boolean gameOver = false;

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        while (!gameOver) {

            ballPos = random.nextInt(width);

            for (int row = 0; row < 10; row++) {

                clearScreen();

                for (int i = 0; i < width; i++) {
                    if (i == ballPos && row < 9)
                        System.out.print("O");
                    else if (i == playerPos && row == 9)
                        System.out.print("A");
                    else
                        System.out.print(" ");
                }

                System.out.println();
                Thread.sleep(200);
            }

            if (ballPos == playerPos) {
                score++;
                System.out.println("Caught! Score: " + score);
            } else {
                System.out.println("Missed! Game Over.");
                gameOver = true;
            }

            if (!gameOver) {
                System.out.println("Move Left (A) or Right (D): ");
                char move = sc.next().toLowerCase().charAt(0);

                if (move == 'a' && playerPos > 0)
                    playerPos--;
                else if (move == 'd' && playerPos < width - 1)
                    playerPos++;
            }
        }

        System.out.println("Final Score: " + score);
    }

    static void clearScreen() {
        for (int i = 0; i < 30; i++)
            System.out.println();
    }
}
    

