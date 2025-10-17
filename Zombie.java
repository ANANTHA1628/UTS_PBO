
public abstract class Zombie implements Destroyable {
    protected double health; 
    protected int level;

    public Zombie(double health, int level) {
        this.health = health;
        this.level = level;
    }

    public abstract void heal();

    public int getHealth() {
        return (int) Math.round(health);
    }

    public int getLevel() {
        return level;
    }

    public String getInfo() {
        return "Health = " + getHealth() + "\nLevel = " + level + "\n";
    }
}