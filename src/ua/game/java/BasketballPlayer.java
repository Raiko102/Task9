package ua.game.java;

import java.util.Objects;

public class BasketballPlayer extends Player {
    private int pointsScored;
    private double heightMeters;

    public BasketballPlayer(String name, int age, String team, double heightMeters, int pointsScored) {
        super(name, age, team);
        this.heightMeters = heightMeters;
        this.pointsScored = pointsScored;
    }

    public void scorePoints(int points) {
        pointsScored += points;
        System.out.println(getName() + " набирає " + points + " очок! Усього: " + pointsScored);
    }

    @Override
    public void play() {
        System.out.println(getName() + " грає в баскетбол (зріст " + heightMeters + " м) за " + getTeam());
    }

    @Override
    public BasketballPlayer clone() {
        return (BasketballPlayer) super.clone();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        BasketballPlayer that = (BasketballPlayer) o;
        return pointsScored == that.pointsScored
                && Double.compare(that.heightMeters, heightMeters) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pointsScored, heightMeters);
    }

    @Override
    public String toString() {
        return "BasketballPlayer{" + super.toString()
                + ", heightMeters=" + heightMeters + ", pointsScored=" + pointsScored + "}";
    }
}
