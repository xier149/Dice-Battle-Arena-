import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * Driver class
 */
public class Main {
    /**
     * @param args command-line
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Create fighters
        ArrayList<Fighter> fighters = new ArrayList<>();
        fighters.add(new Fighter("Goblin", 20, 3));
        fighters.add(new Fighter("Orc", 25, 4));
        fighters.add(new Fighter("Elf", 18, 5));
        fighters.add(new Fighter("Knight", 30, 6));
        fighters.add(new Fighter("Wizard", 15, 7));

        System.out.println("=== Dice Battle Arena ===");
        System.out.println("Starting Fighters:");
        for (Fighter f : fighters) {
            System.out.println(f.getName() + " (HP: " + f.getHp() + ", AP: " + f.getAttackPower() + ")");
        }

        int round = 1;
        while (fighters.stream().filter(Fighter::isAlive).count() > 1) {
            System.out.println("\n=== Round " + round + " ===");
            Collections.shuffle(fighters); // randomize turn order

            for (Fighter attacker : fighters) {
                if (!attacker.isAlive()) continue;

                // pick random target
                Fighter target;
                do {
                    target = fighters.get((int)(Math.random() * fighters.size()));
                } while (!target.isAlive() || target == attacker);

                // overloaded methods
                int dmg;
                if (round % 3 == 1) {
                    dmg = BattleUtils.rollAttack();
                } else if (round % 3 == 2) {
                    dmg = BattleUtils.rollAttack(attacker.getAttackPower());
                } else {
                    dmg = BattleUtils.rollAttack("sword", attacker.getAttackPower());
                }

                target.takeDamage(dmg);
                System.out.println(BattleUtils.formatLog(attacker.getName(), target.getName(), dmg));

                if (!target.isAlive()) {
                    System.out.println(BattleUtils.formatLog(target.getName() + " has been eliminated!"));
                }
            }
            round++;
        }

        // winner
        Fighter winner = fighters.stream().filter(Fighter::isAlive).findFirst().orElse(null);
        System.out.println("\n=== Battle Over ===");
        if (winner != null) {
            System.out.println("Winner: " + winner.getName() + " with " + winner.getHp() + " HP left!");
        }
        sc.close();
    }
}
