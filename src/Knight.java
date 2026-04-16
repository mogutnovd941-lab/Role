import java.util.Random;

public class Knight implements Attacker {
    String name;
    int power;
    int agility;
    int experience;
    int gold;
    int hp;

    public Knight(int agility, int experience, int gold, int hp, int power) {
        this.agility = agility;
        this.experience = experience;
        this.gold = gold;
        this.hp = hp;
        this.power = power;
    }

    @Override
    public int attack(int strenght) {
        if (new Random().nextInt(100) > 80) {
            strenght *= 2;
        }
        if (agility + new Random().nextInt(10, 20) > 90) {
            return strenght;
        } else return 0;
    }
}