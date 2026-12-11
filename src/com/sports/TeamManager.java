package com.sports;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class TeamManager {
    ArrayList<Player> players = new ArrayList<>();

    public void addPlayer(Player p) {
        for (Player existing : players) {
            if (existing.getPlayerId() == p.getPlayerId()) {
                System.out.println("Player ID already exists!");
                System.out.println("Please enter a different ID.");
                return;
            }
        }
        players.add(p);
        System.out.println("Player added successfully!");
    }

    public void viewAllPlayers() {
        if (players.isEmpty()) {
            System.out.println("No players available.");
            return;
        }
        for (Player p : players) {
            System.out.println("Player ID: " + p.getPlayerId());
            System.out.println("Name: " + p.getPlayerName());
            System.out.println("Jersey Number: " + p.getJerseyNumber());
            System.out.println("Age: " + p.getAge());
            System.out.println("Role: " + p.getRole());
            System.out.println("Performance: " + p.getPerformanceScore());
            System.out.println("----------------------");
        }
    }

    public void searchPlayer(int id) {
        for (Player p : players) {
            if (p.getPlayerId() == id) {
                System.out.println("Player Found!");
                System.out.println("Name: " + p.getPlayerName());
                System.out.println("Jersey Number: " + p.getJerseyNumber());
                System.out.println("Age: " + p.getAge());
                System.out.println("Role: " + p.getRole());
                System.out.println("Performance: " + p.getPerformanceScore());
                return;
            }
        }
        System.out.println("Player not found.");
    }

    public void updatePlayer(int id, Scanner sc) {
        for (Player p : players) {
            if (p.getPlayerId() == id) {
                int choice;
                do {
                    System.out.println("\n===== UPDATE PLAYER =====");
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Age");
                    System.out.println("3. Update Role");
                    System.out.println("4. Update Performance Score");
                    System.out.println("5. Update Jersey Number");
                    System.out.println("6. Update All Details");
                    System.out.println("7. Back to Main Menu");
                    System.out.print("Enter your choice:");
                    choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter New Name:");
                            p.setPlayerName(sc.nextLine());
                            System.out.println("Name updated successfully!");
                            break;
                        case 2:
                            System.out.print("Enter New Age:");
                            p.setAge(sc.nextInt());
                            sc.nextLine();
                            System.out.println("Age updated successfully!");
                            break;
                        case 3:
                            System.out.print("Enter New Role:");
                            p.setRole(sc.nextLine());
                            System.out.println("Role updated successfully!");
                            break;
                        case 4:
                            System.out.print("Enter New Performance Score:");
                            p.setPerformanceScore(sc.nextDouble());
                            sc.nextLine();
                            System.out.println("Performance updated successfully!");
                            break;
                        case 5:
                            System.out.print("Enter New Jersey Number:");
                            p.setJerseyNumber(sc.nextInt());
                            sc.nextLine();
                            System.out.println("Jersey Number updated successfully!");
                            break;
                        case 6:
                            System.out.print("Enter New Name:");
                            p.setPlayerName(sc.nextLine());
                            System.out.print("Enter New Age:");
                            p.setAge(sc.nextInt());
                            sc.nextLine();
                            System.out.print("Enter New Role:");
                            p.setRole(sc.nextLine());
                            System.out.print("Enter New Performance Score:");
                            p.setPerformanceScore(sc.nextDouble());
                            sc.nextLine();
                            System.out.print("Enter New Jersey Number:");
                            p.setJerseyNumber(sc.nextInt());
                            sc.nextLine();
                            System.out.println("All details updated successfully!");
                            break;
                        case 7:
                            System.out.println("Returning to Main Menu...");
                            break;
                        default:
                            System.out.println("Invalid choice!");
                    }
                } while (choice != 7);
                return;
            }
        }
        System.out.println("Player not found.");
    }

    public void deletePlayer(int id) {
        for (Player p : players) {
            if (p.getPlayerId() == id) {
                players.remove(p);
                System.out.println("Player deleted successfully!");
                return;
            }
        }
        System.out.println("Player not found.");
    }

    public void sortPlayersByPerformance() {
        if (players.isEmpty()) {
            System.out.println("No players available.");
            return;
        }
        Collections.sort(players, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Double.compare(p2.getPerformanceScore(), p1.getPerformanceScore());
            }
        });
        System.out.println("Players sorted by performance!");
        viewAllPlayers();
    }

    public void selectBest11Players() {
        if (players.size() < 11) {
            System.out.println("At least 11 players are required!");
            return;
        }
        ArrayList<Player> sortedPlayers = new ArrayList<>(players);
        Collections.sort(sortedPlayers, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {
                return Double.compare(p2.getPerformanceScore(), p1.getPerformanceScore());
            }
        });
        System.out.println("===== BEST 11 PLAYERS =====");
        for (int i = 0; i < 11; i++) {
            Player p = sortedPlayers.get(i);
            System.out.println((i + 1) + ". " + p.getPlayerName() + " - Jersey: " + p.getJerseyNumber() + " - " + p.getRole() + " - Score: " + p.getPerformanceScore());
        }
    }

    public void savePlayersToFile() {
        try {
            FileWriter writer = new FileWriter("players.txt");
            for (Player p : players) {
                writer.write(p.getPlayerId() + "," + p.getPlayerName() + "," + p.getAge() + "," + p.getRole() + "," + p.getPerformanceScore() + "," + p.getJerseyNumber() + "\n");
            }
            writer.close();
            System.out.println("Players saved successfully!");
        } catch (IOException e) {
            System.out.println("Error while saving players!");
        }
    }

    public void loadPlayersFromFile() {
        players.clear();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("players.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String role = data[3];
                double score = Double.parseDouble(data[4]);
                int jerseyNumber = 0;
                if (data.length >= 6) {
                    jerseyNumber = Integer.parseInt(data[5]);
                }
                Player p = new Player(id, name, age, role, score, jerseyNumber);
                players.add(p);
            }
            reader.close();
            System.out.println("Players loaded successfully!");
        } catch (IOException e) {
            System.out.println("No saved player file found or file error!");
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid player data in file!");
        }
    }
}
