# Sports Team Selection System

A console-based Java application (`com.sports`) for managing sports player records, ranking players by performance score, and selecting the top 11 players.

## Project Structure

- `src/com/sports/Main_Program.java` — Interactive console menu for all player and team operations.
- `src/com/sports/Player.java` — Player model storing `playerId`, `playerName`, `age`, `role`, `performanceScore`, and `jerseyNumber`.
- `src/com/sports/TeamManager.java` — Manages the `ArrayList<Player>` collection, sorting, top-11 selection, and file persistence (`players.txt`).

## Features

1. Add Player (with duplicate ID check)
2. View All Players
3. Search Player by ID
4. Update Player details (individual fields or all details)
5. Delete Player by ID
6. Sort Players by Performance Score (descending)
7. Select Best 11 Players (requires at least 11 players)
8. Save Players to `players.txt`
9. Load Players from `players.txt`

## How to Compile & Run

```bash
javac -d out src/com/sports/*.java
java -cp out com.sports.Main_Program
```
