public class Seller {
    int poisonHealth = 20;
    int poisonAgility = 20;

    public void sell(Knight knight, int itemType) {
        if (knight.gold < 50) {
            System.out.println("Возвращайся когда будут деньги");
        } else
            switch (itemType) {
                case 1:
                    knight.hp += poisonHealth;
                    knight.gold -= 50;
                    System.out.println("Здоровье: " + knight.hp);
                    System.out.println("Золото: " + knight.gold);
                    System.out.println("Удачной дороги сталкер");
                    break;
                case 2:
                    knight.agility += poisonAgility;
                    knight.gold -= 50;
                    System.out.println("Ловкость: " + knight.agility);
                    System.out.println("Золото: " + knight.gold);
                    System.out.println("Удачной дороги сталкер");
                    break;
        }
    }
}