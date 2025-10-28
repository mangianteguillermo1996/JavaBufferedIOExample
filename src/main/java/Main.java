import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        //CREAR LISTA DE EMPLEADOS

        List<Employee> employees = new ArrayList<>();

        Employee employee1 = new Employee("Juan", "Perez",1001,2300.00);
        Employee employee2 = new Employee("Pedro", "Letor",1002,2000.00);
        Employee employee3 = new Employee("Horacio", "Martinez",1003,1300.00);
        Employee employee4 = new Employee("Alberto", "Ronda",1004,4300.00);

        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);
        employees.add(employee4);

        File.saveEmployeeSpecialFormat(employees);

    }
}
