package ua.game.java;

import java.util.Objects;

public class FootballPlayer extends Player {
    private int goalsScored;
    private String position;

    public FootballPlayer(String name, int age, String team, String position, int goalsScored) {
        super(name, age, team); // ініціалізація стану базового класу
        this.position = position;
        this.goalsScored = goalsScored;
    }

    public void scoreGoal() {
        goalsScored++;
        System.out.println(getName() + " забиває гол! Усього голів: " + goalsScored);
    }

    @Override
    public void play() {
        System.out.println(getName() + " грає у футбол на позиції " + position + " за " + getTeam());
    }

    @Override
    public FootballPlayer clone() {
        return (FootballPlayer) super.clone();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        FootballPlayer that = (FootballPlayer) o;
        return goalsScored == that.goalsScored && Objects.equals(position, that.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), goalsScored, position);
    }

    @Override
    public String toString() {
        return "FootballPlayer{" + super.toString()
                + ", position='" + position + "', goalsScored=" + goalsScored + "}";
    }
}
