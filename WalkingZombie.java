public class WalkingZombie extends Zombie {

    public WalkingZombie(double health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        if (level == 1) {
            health += health * 0.20;
        } else if (level == 2) {
            health += health * 0.30;
        } else if (level == 3) {
            health += health * 0.40;
        }
    }

    @Override
    public void destroyed() {
        health -= health * 0.20;
        if (health < 0) health = 0;
    }

    public String getZombieInfo() {
        return "Walking Zombie Data = \n" + getInfo();
    }
}