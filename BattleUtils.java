import java.util.Random;

/**
 * Utility class for battle calculations and combat logging.
 */
public class BattleUtils {
    private static Random rand = new Random();

    /**
     * @return damage value from 1 to 6
     */
    public static int rollAttack() {
        return rand.nextInt(6) + 1;
    }

    /**
     * @param bonus extra damage added
     * @return damage value
     */
    public static int rollAttack(int bonus) {
        return rand.nextInt(6) + 1 + bonus;
    }

    /**
     * @param weapon weapon name (sword, axe, etc.)
     * @param bonus extra damage added
     * @return damage value
     */
    public static int rollAttack(String weapon, int bonus) {
        int baseRoll = rand.nextInt(6) + 1;
        if (weapon.equalsIgnoreCase("sword")) {
            baseRoll += 2;
        } else if (weapon.equalsIgnoreCase("axe")) {
            baseRoll += 3;
        }
        return baseRoll + bonus;
    }

    /** Format event */
    public static String formatLog(String event) {
        return "[LOG] " + event;
    }

    /** Format attacker and damage */
    public static String formatLog(String attacker, int damage) {
        return attacker + " deals " + damage + " damage!";
    }

    /** Format attacker, target, and damage */
    public static String formatLog(String attacker, String target, int damage) {
        return attacker + " hits " + target + " for " + damage + " dmg!";
    }
}
