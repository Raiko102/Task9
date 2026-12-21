package ua.game.java;

import java.util.Objects;

public class Player implements Cloneable {
    private String name;
    private int age;
    private String team;

    public Player(String name, int age, String team) {
        this.name = name;
        this.age = age;
        this.team = team;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getTeam() {
        return team;
    }

    public void play() {
        System.out.println(name + " грає за команду " + team);
    }

    @Override
    public Player clone() {
        try {
            return (Player) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонування не підтримується", e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return age == player.age
                && Objects.equals(name, player.name)
                && Objects.equals(team, player.team);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, team);
    }

    @Override
    public String toString() {
        return "Player{name='" + name + "', age=" + age + ", team='" + team + "'}";
    }
}
