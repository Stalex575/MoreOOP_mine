package lab.kickstrat;

import java.util.Random;

import lab.Character;

public class NobleKick implements KickStrategy {
    private final static Random random = new Random();

    @Override
    public void kick(Character kicker, Character target) {
        int damage = 1 + random.nextInt(kicker.getPower());
        target.setHp(target.getHp() - damage);
    }
    
}