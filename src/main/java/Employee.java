import java.io.Serializable;

public class Employee implements Serializable {

    private String fistName;
    private String lastName;
    private Integer employeeFile;
    private Double salary;

    public Employee(String fistName, String lastName, Integer employeeFile, Double salary) {
        this.fistName = fistName;
        this.lastName = lastName;
        this.employeeFile = employeeFile;
        this.salary = salary;
    }

    public String getFistName() {
        return fistName;
    }

    public void setFistName(String fistName) {
        this.fistName = fistName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getEmployeeFile() {
        return employeeFile;
    }

    public void setEmployeeFile(Integer employeeFile) {
        this.employeeFile = employeeFile;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
            return fistName + ", " + lastName + ", " + employeeFile + ", " + salary;
    }
}
