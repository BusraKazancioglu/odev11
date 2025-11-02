package odev11;

public class GameCharacter {


    private String name;
    private String characterClass;
    private int health;
    private int mana;
    private int strength;
    private int agility;

    private GameCharacter(Builder builder) {
        this.name = builder.name;
        this.characterClass = builder.characterClass;
        this.health = builder.health;
        this.mana = builder.mana;
        this.strength = builder.strength;
        this.agility = builder.agility;
    }

    public static class Builder {
        private String name;
        private String characterClass;
        private int health;
        private int mana;
        private int strength;
        private int agility;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setCharacterClass(String characterClass) {
            this.characterClass = characterClass;
            return this;
        }

        public Builder setHealth(int health) {
            this.health = health;
            return this;
        }

        public Builder setMana(int mana) {
            this.mana = mana;
            return this;
        }

        public Builder setStrength(int strength) {
            this.strength = strength;
            return this;
        }

        public Builder setAgility(int agility) {
            this.agility = agility;
            return this;
        }

        public GameCharacter build() {
            return new GameCharacter(this);
        }
    }

    @Override
    public String toString() {
        return "Karakter: " + name + " (" + characterClass + ") " +
                "HP=" + health + ", Mana=" + mana +
                ", Güç=" + strength + ", Çeviklik=" + agility;
    }
}



