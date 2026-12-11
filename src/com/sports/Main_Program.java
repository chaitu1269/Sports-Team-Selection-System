package com.sports;

import java.util.Scanner;

public class Main_Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TeamManager manager = new TeamManager();

        manager.loadPlayersFromFile();

        int choice;
        do {
            System.out.println("\n===== SPORTS TEAM SELECTION SYSTEM =====");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3. Search Player");
            System.out.println("4. Update Player");
            System.out.println("5. Delete Player");
            System.out.println("6. Sort Players by Performance");
            System.out.println("7. Select Best 11 Players");
            System.out.println("8. Save Players to File");
            System.out.println("9. Load Players from File");
            System.out.println("10. Exit");
            System.out.print("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Player ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Player Name:");
                    String name = sc.nextLine();
                    System.out.print("Enter Age:");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Role:");
                    String role = sc.nextLine();
                    System.out.print("Enter Performance Score:");
                    double score = sc.nextDouble();
                    System.out.print("Enter Jersey Number:");
                    int jerseyNumber = sc.nextInt();

                    Player p = new Player(id, name, age, role, score, jerseyNumber);
                    manager.addPlayer(p);
                    break;

                case 2:
                    manager.viewAllPlayers();
                    break;

                case 3:
                    System.out.print("Enter Player ID to Search:");
                    int searchId = sc.nextInt();
                    manager.searchPlayer(searchId);
                    break;

                case 4:
                    System.out.print("Enter Player ID to Update:");
                    int updateId = sc.nextInt();
                    manager.updatePlayer(updateId, sc);
                    break;

                case 5:
                    System.out.print("Enter Player ID to Delete:");
                    int deleteId = sc.nextInt();
                    manager.deletePlayer(deleteId);
                    break;

                case 6:
                    manager.sortPlayersByPerformance();
                    break;

                case 7:
                    manager.selectBest11Players();
                    break;

                case 8:
                    manager.savePlayersToFile();
                    break;

                case 9:
                    manager.loadPlayersFromFile();
                    break;

                case 10:
                    manager.savePlayersToFile();
                    System.out.println("Thank you for using Sports Team Selection System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 10);

        sc.close();
    }
}
