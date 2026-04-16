import java.util.Random;

public class BattlePerson extends Thread {
    Monster monster = createMonster();

    public void fight(Knight knight, Monster monster) throws InterruptedException {
        Runnable runnable = () -> {
            while (true) {
                new BattlePerson().battle(knight, monster);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if (knight.hp <= 0) {
                    System.out.println("Храбрый рыцарь пал в бою");
                    break;
                }

                if (monster.hp <= 0) {
                    System.out.println("Монстр повержен");
                    knight.gold += monster.gold;
                    System.out.println("Вы получаете " + monster.gold + " золота");
                    knight.experience += monster.experience;
                    System.out.println("Вы получаете " + monster.experience + " единиц опыта");
                    break;
                }
            }
        };
        Thread thread = new Thread(runnable);
        thread.start();
        thread.join();
    }

    public boolean battle(Knight knight, Monster monster) {
        monster.hp -= knight.attack(knight.power);
        System.out.println("Вы наносите удар");
        if (knight.attack(knight.power) == 0) {
            System.out.println("Вы промахнулись");
        }

        System.out.println("У монстра осталось " + monster.hp + " единиц здоровья");
        System.out.println("Монстр атакует");
        knight.hp -= monster.attacker.attack(monster.power);
        System.out.println("У вас осталось " + knight.hp + " единиц здоровья");
        return false;
    }

    public Monster createMonster() {
        Random random = new Random();
        if (random.nextInt(2) == 1) {
            return new Goblin(80, 35, 32, 35, "Гоблин", 5);
        } else return new Skeleton(80, 18, 20, 27, "Скелет", 10);
    }
}