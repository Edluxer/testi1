package main;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;

public class AnimalTest {
    private Animal animal;

    @Before
    public void init() {
        animal = new Animal("Dog", 5);
    }
    
    @Test
    public void testAnimalGetAge() {
        int expected = 5;
        int actual = animal.getAge();
        assertEquals(expected, actual);
    }

    @Test
    public void testAnimalGetName() {
        String expected = "Dog";
        String actual = animal.getName();
        assertEquals(expected, actual);
    }

    @Test
    public void testAnimalShout() {
        String expected = "<default shout>";
        String actual = animal.shout();
        assertEquals(expected, actual);
    }

    @Test
    public void testAnimalInvalidAge() {
        Animal animal = new Animal("Dog", -10);
        int expected = 0;
        int actual = animal.getAge();
        assertEquals(expected, actual);
    }

    @Test
    public void testAnimalInvalidName() {
        Animal animal = new Animal("", 5);
        String expected = "Undefined";
        String actual = animal.getName();
        assertEquals(expected, actual);
    }


}
