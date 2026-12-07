/**
 * Program Desc:
 * Represents a person with a name. Person is the topmost superclass in the
 * HR hierarchy and holds the current year shared by all of its subclasses.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/05/2026
 */

public class Person {
    private String name;
    public static final int CURRENT_YEAR = 2026;

    /**
     * No-arg constructor. Sets name to "No name yet".
     */
    public Person() {
        name = "No name yet";
    }

    /**
     * Constructor that sets the person's name.
     *
     * @param name the person's name
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * Sets the person's name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the person's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the person's name formatted for printing.
     *
     * @return "Name: " followed by the name
     */
    public String toString() {
        return "Name: " + name;
    }
}