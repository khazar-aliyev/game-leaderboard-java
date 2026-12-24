import java.util.ArrayList;
import java.util.Scanner;
public class Lab08GameApp {
    public static void main(String[] args) {
        ArrayList<Game> games = new ArrayList<Game>();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1 - Create New Game");
            System.out.println("2 - Select Game");
            System.out.println("3 - Display All Games");
            System.out.println("4 - Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1) {
                System.out.print("Enter the name of the new game: ");
                String gameName = scanner.nextLine();
                Game newGame = new Game(gameName);
                boolean exists = false;
                for (int i = 0; i < games.size(); i++) {
                    if (games.get(i).getGameName().equalsIgnoreCase(newGame.getGameName())) {
                        exists = true;
                    }
                }
                if (exists) {
                    System.out.println("A game named \"" + newGame.getGameName() + "\" already exists.");
                } else {
                    games.add(newGame);
                    System.out.println("Game \"" + newGame.getGameName() + "\" was created successfully.");
                }
            } else if (choice == 2) {
                if (games.isEmpty()) {
                    System.out.println("There are no games yet. Create a game first.");
                } else {
                    System.out.println("\nAvailable games:");
                    for (int i = 0; i < games.size(); i++) {
                        System.out.println((i + 1) + " - " + games.get(i).getGameName());
                    }
                    System.out.print("Select a game number: ");
                    int number = scanner.nextInt();
                    scanner.nextLine();
                    if (number < 1 || number > games.size()) {
                        System.out.println("Invalid game number.");
                    } else {
                        Game game = games.get(number - 1);
                        int gameChoice = 0;
                        while (gameChoice != 7) {
                            System.out.println("\n=== " + game.getGameName() + " ===");
                            System.out.println("1 - Add Player");
                            System.out.println("2 - Update Player Score");
                            System.out.println("3 - Remove Players Below Threshold");
                            System.out.println("4 - Display Player by ID");
                            System.out.println("5 - Display Leaderboard");
                            System.out.println("6 - Search Player by Name");
                            System.out.println("7 - Return to Main Menu");
                            System.out.print("Enter your choice: ");
                            gameChoice = scanner.nextInt();
                            scanner.nextLine();
                            if (gameChoice == 1) {
                                System.out.print("Enter player ID: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter player name: ");
                                String name = scanner.nextLine();
                                System.out.print("Enter player score: ");
                                int score = scanner.nextInt();
                                scanner.nextLine();
                                if (game.insertPlayer(id, name, score)) {
                                    System.out.println("Player added.");
                                } else {
                                    System.out.println("Player could not be added (invalid information, duplicate ID, or the game is full).");
                                }
                            } else if (gameChoice == 2) {
                                System.out.print("Enter player ID: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Enter new score: ");
                                int newScore = scanner.nextInt();
                                scanner.nextLine();
                                if (game.updateScore(id, newScore)) {
                                    System.out.println("Score updated.");
                                } else {
                                    System.out.println("Score could not be updated (player does not exist or the score is negative).");
                                }
                            } else if (gameChoice == 3) {
                                System.out.print("Enter score threshold: ");
                                int threshold = scanner.nextInt();
                                scanner.nextLine();
                                int removed = game.removeBelow(threshold);
                                System.out.println(removed + " player(s) removed.");
                            } else if (gameChoice == 4) {
                                System.out.print("Enter player ID: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();
                                game.displayPlayer(id);
                            } else if (gameChoice == 5) {
                                game.displayLeaderboard();
                            } else if (gameChoice == 6) {
                                System.out.print("Enter player name: ");
                                String name = scanner.nextLine();
                                game.displayPlayersByName(name);
                            } else if (gameChoice == 7) {
                                System.out.println("Returning to the main menu...");
                            } else {
                                System.out.println("Invalid choice. Please enter a number from 1 to 7.");
                            }
                        }
                    }
                }
            } else if (choice == 3) {
                if (games.isEmpty()) {
                    System.out.println("There are no games yet.");
                } else {
                    System.out.println("\nAvailable games:");
                    for (int i = 0; i < games.size(); i++) {
                        System.out.println((i + 1) + " - " + games.get(i).getGameName());
                    }
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
            }
        }
        scanner.close();
    }
}