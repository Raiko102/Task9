package ua.game.java;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        FootballPlayer fp = new FootballPlayer("Олег", 24, "Карпати", "Нападник", 12);
        BasketballPlayer bp = new BasketballPlayer("Максим", 26, "Дніпро", 2.04, 340);

        // Поліморфізм: звернення через тип базового класу
        List<Player> roster = List.of(fp, bp);
        for (Player p : roster) {
            p.play();
        }

        // Унікальні методи підкласів
        fp.scoreGoal();
        bp.scorePoints(3);

        // Перевірка контракту clone()
        FootballPlayer fpClone = fp.clone();
        System.out.println("Окремий об'єкт: " + (fpClone != fp)); // true
        System.out.println("Еквівалентні: " + fpClone.equals(fp));  // true
    }
}
