import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Knight knight = new Knight(80, 50, 100, 100, 20);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Приветствую тебя путник твой долг спасти мир от полчищ гоблинов и восставшей нежити");
        System.out.println("Введите имя персонажа");
        knight.name = scanner.nextLine();
        System.out.println("Здравствуй " + knight.name + "\n" + "Удачной охоты");
        int choice;
        boolean game = true;
        while (game) {
            System.out.println("Выберите куда хотите пойти");
            System.out.println("1. К торговцу" + "\n2. В темный лес" + "\n3. На выход");
            choice = scanner.nextInt();
            if (choice == 1) {

                System.out.println("Привет странник");
                System.out.println("У меня есть то что тебе нужно");
                System.out.println("1. Зелье здоровья: +20 к здоровью\n2. Зелье ловкости: +20 к ловкости\n3. Назад");
                choice = scanner.nextInt();
                boolean isSell = true;
                while (isSell) {
                    if (knight.gold < 50) {
                        isSell = false;
                    }
                    if (choice == 1) {
                        new Seller().sell(knight, 1);
                        isSell = false;
                    } else if (choice == 2) {
                        new Seller().sell(knight, 2);
                    }else if (choice == 3) {
                        isSell = false;
                    }
                }
            } else if (choice == 2) {
                boolean isFight = true;
                while (isFight) {
                    System.out.println("Бой начался");
                    BattlePerson battlePerson = new BattlePerson();
                    battlePerson.fight(knight, battlePerson.createMonster());
                    if (knight.hp <= 0) {
                        game = false;
                    }
                    System.out.println("Хотите продолжить?");
                    System.out.println("1.Да\n2.Нет");
                    choice = scanner.nextInt();
                    if (choice == 2) {
                        isFight = false;
                    }
                }
            } else if (choice == 3) {
                game = false;
            }
        }
    }
}