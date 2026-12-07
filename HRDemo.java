/**
 * Driver for Lab 10. Creates FullTime, Adjunct, and Employee objects, stores
 * them in a Person array, and prints each one using polymorphism. Uses
 * equals() to confirm wilma and wilma2 are the same person, updates wilma's
 * name, and prints the corrected staff list.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/05/2026
 */
public class HRDemo {
    /**
     * Main method. Runs the HR demo.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // (1) FullTime object fred
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);

        // (2) Adjunct object barney
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        // (3) Default FullTime object wilma
        FullTime wilma = new FullTime();

        // (4)-(7) Update wilma using setters
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        // (8) Employee object betty
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");

        // (9) FullTime object wilma2
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        // (10) Person is the topmost superclass, so staff is a Person array
        Person[] staff = {fred, barney, wilma, betty, wilma2};

        // (11) Print each staff object
        printStaff(staff);

        // (12) Determine if wilma and wilma2 are the same person
        boolean samePerson = wilma.equals(wilma2);
        System.out.println("wilma and wilma2 are the same person: " + samePerson);
        System.out.println();

        // (13) After confirming they are the same, update wilma's name
        if (samePerson)
            wilma.setName("Slate, Wilma");

        // (14) staff2 without the duplicate wilma2
        Person[] staff2 = {fred, barney, wilma, betty};

        // (15) Repeat step 11
        printStaff(staff2);
    }

    /**
     * Prints "Employee" with its number followed by each object in
     * the array, with a blank line after each entry.
     *
     * @param people the array of Person objects to print
     */
    public static void printStaff(Person[] people) {
        for (int i = 0; i < people.length; i++) {
            System.out.println("Employee" + (i + 1));
            System.out.println(people[i]);
            System.out.println();
        }
    }
}