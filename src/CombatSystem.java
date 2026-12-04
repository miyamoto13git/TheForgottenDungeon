import java.util.Scanner;

public class CombatSystem {
    private final Scanner scanner;

    public CombatSystem(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean fight(Player player, Enemy enemy) {
        System.out.println();
        System.out.println("A " + enemy.getName() + " attacks!");

        while (player.isAlive() && enemy.isAlive()) {
            System.out.println();
            System.out.println(player.getName() + " HP: " + player.getHealth()
                    + " | " + enemy.getName() + " HP: " + enemy.getHealth());
            System.out.println("1. Attack");
            System.out.println("2. Defend");

            int choice = readCombatChoice();

            if (choice == 1) {
                int damage = Math.max(1, player.getAttack() - 2);
                enemy.takeDamage(damage);
                System.out.println("You deal " + damage + " damage.");
            } else {
                System.out.println("You brace for the enemy's attack.");
            }

            if (enemy.isAlive()) {
                int damage = Math.max(1, enemy.getAttack() - player.getDefense());

                if (choice == 2) {
                    damage = Math.max(1, damage / 2);
                }

                player.takeDamage(damage);
                System.out.println(enemy.getName() + " deals " + damage + " damage.");
            }
        }

        return player.isAlive();
    }

    private int readCombatChoice() {
        while (true) {
            System.out.print("Your choice: ");
            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                return 1;
            }

            if (input.equals("2")) {
                return 2;
            }

            System.out.println("Please enter 1 or 2.");
        }
    }
}