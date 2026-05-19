/**
 * Fighter class represents a combatant.
 * Each fighter has a name, hit points (HP), and attack power.
 */
public class Fighter {
    private String name;
    private int hp;
    private int attackPower;

    /**
     * @param name the fighter's name
     * @param hp the starting hit points
     * @param attackPower the base attack power
     */
    public Fighter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    
    public String getName() { return name; }

   
    public int getHp() { return hp; }

    
    public int getAttackPower() { return attackPower; }

    /** Reduce HP by damage amount */
    public void takeDamage(int dmg) {
        hp = Math.max(0, hp - dmg);
    }

    /** @return true if fighter is still alive */
    public boolean isAlive() { return hp > 0; }
}
