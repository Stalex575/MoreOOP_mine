package lab;
import java.util.Random;

import lab.kickstrat.KickStrategy;
import lab.kickstrat.NobleKick;

abstract public class Noble extends Character {
    private final static Random random = new Random();

    public Noble(int minPower, int maxPower, int minHp, int maxHp, KickStrategy kickStrategy) {
        super(random.nextInt(maxPower - minPower) + minPower, random.nextInt(maxHp - minHp) + minHp, new NobleKick());
    }


}
