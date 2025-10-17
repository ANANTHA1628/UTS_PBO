public class Tester {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1); 
        JumpingZombie jz = new JumpingZombie(100, 2); 
        Barrier b = new Barrier(100);
        Plant p = new Plant();

        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("----------------------");

        System.out.println("Plant menyerang 4x...");
        for (int i = 0; i < 4; i++) {
            if (wz.getHealth() > 0) p.doDestroy(wz);
            if (jz.getHealth() > 0) p.doDestroy(jz);
            if (b.getStrength() > 0) p.doDestroy(b);
        }

        System.out.println();
        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("----------------------");

        System.out.println("Zombie menyembuhkan diri...");
        if (wz.getHealth() > 0) wz.heal();
        if (jz.getHealth() > 0) jz.heal();

        System.out.println();
        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());
        System.out.println("----------------------");

        System.out.println("Plant menyerang lagi sampai ada yang kalah...");
        int rounds = 0;
        while ((wz.getHealth() > 0 || jz.getHealth() > 0) && b.getStrength() > 0) {
            rounds++;
            if (wz.getHealth() > 0) p.doDestroy(wz);
            if (jz.getHealth() > 0) p.doDestroy(jz);
            if (b.getStrength() > 0) p.doDestroy(b);
            if (rounds > 10) break; 
        }

        System.out.println();
        System.out.println("=== Kondisi Akhir ===");
        System.out.println(wz.getZombieInfo());
        System.out.println(jz.getZombieInfo());
        System.out.println(b.getBarrierInfo());

        if (wz.getHealth() <= 0) System.out.println("Walking Zombie kalah!");
        if (jz.getHealth() <= 0) System.out.println("Jumping Zombie kalah!");
        if (b.getStrength() <= 0) System.out.println("Barrier kalah!");
    }
}