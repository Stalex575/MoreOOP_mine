package lab;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Random;

import org.reflections.Reflections;

public class CharacterFactory {
    private static final Random random = new Random();

    public Character createCharacter() {
        Reflections reflections = new Reflections("lab");
        ArrayList<Class<? extends Character>> characterClasses = new ArrayList<>(reflections.getSubTypesOf(Character.class));
        characterClasses.removeIf(characterClass -> Modifier.isAbstract(characterClass.getModifiers()));
        int randomIndex = random.nextInt(characterClasses.size());
        try {
            Constructor<? extends Character> constructor = characterClasses.get(randomIndex).getDeclaredConstructor();
            return constructor.newInstance();
        } catch (Exception e) {
            return null;
        }
    }
}
