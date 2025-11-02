package odev11;

public class Test {
    public static void main(String[] args) {

        // Singleton kullanımı
        GameManager manager = GameManager.getInstance();
        manager.startGame();
        manager.increaseScore(15);
        manager.nextLevel();

        System.out.println("----------------");

        // Builder kullanımı
        GameCharacter character = new GameCharacter.Builder()
                .setName("Aragorn")
                .setCharacterClass("Savaşçı")
                .setHealth(120)
                .setMana(50)
                .setStrength(90)
                .setAgility(70)
                .build();

        System.out.println(character);
    }
}

