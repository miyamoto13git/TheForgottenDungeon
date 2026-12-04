# The Forgotten Dungeon

**The Forgotten Dungeon** is a text-based dungeon crawler rpg written in Java. The player chooses a hero and fights through a dungeon in turn-based combat. I split this project into 3 small parts to make it more manageable.

## Author

**Author:** Dejan Lungulovic

## Current version: Submission 1

The first submission is a small playable prototype. It includes a start menu, the Warrior/Mage/Rogue class choice, one dungeon chamber, one skeleton encounter, and simple turn-based actions (attack or defend). It does not yet include room-to-room progression or a boss. This will be added later... hopefully.

## Project structure

```text
TheForgottenDungeon/
├── src/
│   ├── Main.java
│   ├── Game.java
│   ├── Player.java
│   ├── Enemy.java
│   ├── CombatSystem.java
│   └── Room.java
├── AGENTS.md
├── FEATURES.md
├── README.md
└── .gitignore
```

## Run in IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA.
2. Make sure a JDK (Java 17 or newer) is selected in Project Structure.
3. Open `src/Main.java` and click the green run triangle beside `main`.
4. Enter the requested choices in the Run console.

The project uses only the Java standard library and has no external dependencies.

## Git basics

In IntelliJ, open the **Commit** tool window, review the changed files, enter a message such as `Create submission 1 prototype`, and commit. Useful command-line equivalents are `git status`, `git add .`, `git commit -m "Create submission 1 prototype"`, and `git log --oneline`.

To publish on GitHub, create an empty repository named `TheForgottenDungeon` in your own GitHub account, then use IntelliJ's **Git > GitHub > Share Project on GitHub** (or add the repository URL as the `origin` remote and push). Do not share passwords or access tokens in chat.

See [FEATURES.md](FEATURES.md) for the three-submission plan and [AGENTS.md](AGENTS.md) for project contribution instructions.
