import java.util.Random;

public abstract class Monster {
    String name;
    int power;
    int agility;
    int experience;
    int gold;
    int hp;

    public Monster(int agility, int experience, int gold, int hp, String name, int power) {
        this.agility = agility;
        this.experience = experience;
        this.gold = gold;
        this.hp = hp;
        this.name = name;
        this.power = power;
    }

    Attacker attacker = (int x) -> {
        if (new Random().nextInt(100) > 80) {
            x *= 2;
        }
        if (agility + new Random().nextInt(10, 20) > 90) {
            return x;
        } else return 0;
    };
}