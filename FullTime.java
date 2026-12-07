/**
 * Program Desc:
 * Represents a full-time employee. Extends Employee and adds an annual
 * salary, which is printed as currency.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/05/2026
 */
public class FullTime extends Employee {
    private double salary;

    /**
     * No-arg constructor. Calls super() and sets salary to 0.0.
     */
    public FullTime() {
        super();
        salary = 0.0;
    }

    /**
     * Constructor that sets name, hire year, ID number, and salary.
     *
     * @param name     the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum    the employee's ID number
     * @param salary   the employee's annual salary
     */
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Sets the employee's annual salary.
     *
     * @param salary the annual salary
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Returns the employee's annual salary.
     *
     * @return the salary
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Returns the employee's information from Employee plus the salary,
     * formatted as currency with a $, commas, and 2 decimal places.
     *
     * @return the full-time employee's information
     */
    public String toString() {
        return super.toString() +
               String.format("\nSalary: $%,.2f", salary);
    }
}