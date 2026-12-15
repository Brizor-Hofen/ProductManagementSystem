import java.util.Scanner;public class Main {
        public static void main(String[] args) {
            Employee[] employees = new Employee[3];
            employees[0] = new Employee();
            employees[1] = new Employee("Daniel", "Brown", 420000.0);
            employees[2] = new Employee();

            employees[0].setFirstname("Emma");
            employees[0].setLastname("Wilson");
            employees[0].setSalary(350000.0);

            employees[2].setFirstname("Olivia");
            employees[2].setLastname("Taylor");
            employees[2].setSalary(390000.0);
            for(int i=0; i<employees.length; i++){
                System.out.println(employees[i]);
            }
    }
}