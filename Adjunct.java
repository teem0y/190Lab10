/**
 * Program Desc:
 * Represents an adjunct employee. Extends Employee and adds the hours worked
 * and an hourly rate. Salary is calculated as hours times hourly rate.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/05/2026
 */
public class Adjunct extends Employee {
    private double hours;
    private double hrRate;

    /**
     * No-arg constructor. Calls super() and sets hours and hrRate to 0.0.
     */
    public Adjunct() {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /**
     * Constructor that sets name, hire year, ID number, hours, and hourly rate.
     *
     * @param name     the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum    the employee's ID number
     * @param hours    the hours worked
     * @param hrRate   the hourly rate
     */
    public Adjunct(String name, int hireYear, String idNum,
                   double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Sets the hours worked.
     *
     * @param hours the hours worked
     */
    public void setHours(double hours) {
        this.hours = hours;
    }

    /**
     * Returns the hours worked.
     *
     * @return the hours
     */
    public double getHours() {
        return hours;
    }

    /**
     * Sets the hourly rate.
     *
     * @param hrRate the hourly rate
     */
    public void setHrRate(double hrRate) {
        this.hrRate = hrRate;
    }

    /**
     * Returns the hourly rate.
     *
     * @return the hourly rate
     */
    public double getHrRate() {
        return hrRate;
    }

    /**
     * Returns the salary, calculated as hours multiplied by hourly rate.
     *
     * @return the salary
     */
    public double getSalary() {
        return hours * hrRate;
    }

    /**
     * Returns the employee's information from Employee plus hours,
     * hourly rate, and salary. Hourly rate and salary print with
     * 2 decimal places and commas as necessary.
     *
     * @return the adjunct employee's information
     */
    public String toString() {
        return super.toString() +
               "\nHours: " + hours +
               String.format(", Hourly Rate: %,.2f", hrRate) +
               String.format(", Salary: $%,.2f", getSalary());
    }
}