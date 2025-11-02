package odev11;

public class GameManager {
    private static GameManager instance;
    private int score = 0;
    private int level = 1;

    private GameManager() {}

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    public void startGame() {
        System.out.println("Oyun başlatıldı!");
    }

    public void increaseScore(int value) {
        score += value;
        System.out.println("Skor: " + score);
    }

    public void nextLevel() {
        level++;
        System.out.println("Seviye: " + level);
    }


}
