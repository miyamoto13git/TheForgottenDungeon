import java.util.Scanner;

public class Game {
    private final Scanner scanner;

    public Game(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("==============================");
        System.out.println("     THE FORGOTTEN DUNGEON");
        System.out.println("==============================");
        System.out.println("1. Start New Game");
        System.out.println("2. Exit");

        int choice = readChoice("Choose an option: ", 1, 2);

        if (choice == 2) {
            System.out.println("Goodbye, adventurer.");
            return;
        }

        System.out.print("Enter your character's name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            name = "Adventurer";
        }

        Player player = chooseCharacter(name);

        Room firstRoom = new Room(
                "The Forgotten Chamber",
                "Cold stone walls surround you. A skeleton guard steps out of the shadows."
        );

        System.out.println();
        System.out.println(firstRoom.getDescription());

        Enemy enemy = new Enemy("Skeleton Guard", 45, 12, 3);
        CombatSystem combat = new CombatSystem(scanner);

        boolean won = combat.fight(player, enemy);

        if (won) {
            System.out.println("The chamber is quiet. You survived the first encounter!");
        } else {
            System.out.println("Your adventure ends here. You can try again by starting a new game.");
        }
    }

    private Player chooseCharacter(String name) {
        System.out.println();
        System.out.println("Choose your class:");
        System.out.println("1. Warrior - sturdy and well protected");
        System.out.println("2. Mage - powerful attacks, less health");
        System.out.println("3. Rogue - balanced and quick");

        int choice = readChoice("Your choice: ", 1, 3);

        Player player;

        if (choice == 1) {
            player = new Player(name, "Warrior", 150, 20, 10);
        } else if (choice == 2) {
            player = new Player(name, "Mage", 90, 30, 3);
        } else {
            player = new Player(name, "Rogue", 110, 24, 5);
        }

        System.out.println();
        System.out.println("Welcome, " + player.getName() + " the "
                + player.getCharacterClass() + "!");
        System.out.println("HP: " + player.getHealth()
                + " | Attack: " + player.getAttack()
                + " | Defense: " + player.getDefense());

        return player;
    }

    private int readChoice(String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }
            } catch (NumberFormatException ignored) {
                // Ask again if the input is not a number.
            }

            System.out.println("Please enter a number from "
                    + minimum + " to " + maximum + ".");
        }
    }
}
