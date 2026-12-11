package com.sports;

public class Player {
    private int playerId;
    private String playerName;
    private int age;
    private String role;
    private double performanceScore;
    private int jerseyNumber;

    public Player(int playerId, String playerName, int age, String role, double performanceScore, int jerseyNumber) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.age = age;
        this.role = role;
        this.performanceScore = performanceScore;
        this.jerseyNumber = jerseyNumber;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(double performanceScore) {
        this.performanceScore = performanceScore;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }
}
