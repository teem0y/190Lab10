/**
 * Program Desc:
 * Represents an employee. Extends Person and adds the year the employee was
 * hired and an ID number. Two employees are the same person if their ID
 * numbers match.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/05/2026
 */
public class Employee extends Person {
    private int hireYear;
    private String idNum;

    /**
     * No-arg constructor. Calls super(), sets hireYear to 0 and
     * idNum to "Onboarding".
     */
    public Employee() {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructor that sets name, hire year, and ID number.
     *
     * @param name     the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum    the employee's ID number
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the year the employee was hired.
     *
     * @param hireYear the hire year
     */
    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }

    /**
     * Returns the year the employee was hired.
     *
     * @return the hire year
     */
    public int getHireYear() {
        return hireYear;
    }

    /**
     * Sets the employee's ID number.
     *
     * @param idNum the ID number
     */
    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    /**
     * Returns the employee's ID number.
     *
     * @return the ID number
     */
    public String getIdNum() {
        return idNum;
    }

    /**
     * Returns the number of years the employee has worked,
     * calculated as CURRENT_YEAR minus hireYear.
     *
     * @return years of service
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Determines whether two employees are the same person based on
     * idNum, a unique entry in a fictional database (case-insensitive).
     *
     * @param o the object to compare to
     * @return true if o is an object of the same class with the same idNum
     */
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee) o;
            if (idNum.equalsIgnoreCase(copy.idNum))
                isEqual = true;
        }
        return isEqual;
    }

    /**
     * Returns the employee's name, ID number, year hired, and
     * years of service on three lines.
     *
     * @return the employee's information
     */
    public String toString() {
        return super.toString() +
               "\nID Number: " + idNum +
               "\nYear Hired: " + hireYear +
               ", Years Of Service: " + getServiceYears();
    }
}