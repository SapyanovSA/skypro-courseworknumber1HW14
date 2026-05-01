//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Task 11

        EmployeeBook employeeBook1 = new EmployeeBook();

        Employee employee1 = new Employee("Иванов", "Иван", "Иванович", 1, 110_000);
        Employee employee2 = new Employee("Иванов2", "Иван2", "Иванович2", 2, 120_000);
        Employee employee3 = new Employee("Иванов3", "Иван3", "Иванович3", 3, 130_000);
        Employee employee4 = new Employee("Иванов4", "Иван4", "Иванович4", 4, 140_000);
        Employee employee5 = new Employee("Иванов5", "Иван5", "Иванович5", 5, 150_000);
        Employee employee6 = new Employee("Иванов6", "Иван6", "Иванович6", 1, 160_000);
        Employee employee7 = new Employee("Иванов7", "Иван7", "Иванович7", 2, 170_000);
        Employee employee8 = new Employee("Иванов8", "Иван8", "Иванович8", 3, 180_000);
        Employee employee9 = new Employee("Иванов9", "Иван9", "Иванович9", 4, 190_000);
        Employee employee10 = new Employee("Иванов10", "Иван10", "Иванович10", 5, 200_000);
        Employee employee11 = new Employee("Иванов11", "Иван11", "Иванович11", 1, 210_000);

        System.out.println("employeeBook1.addEmployeeBook(employee1) = " + employeeBook1.addEmployeeBook(employee1));
        System.out.println("employeeBook1.addEmployeeBook(employee2) = " + employeeBook1.addEmployeeBook(employee2));
        System.out.println("employeeBook1.addEmployeeBook(employee3) = " + employeeBook1.addEmployeeBook(employee3));
        System.out.println("employeeBook1.addEmployeeBook(employee4) = " + employeeBook1.addEmployeeBook(employee4));
        System.out.println("employeeBook1.addEmployeeBook(employee5) = " + employeeBook1.addEmployeeBook(employee5));
        System.out.println("employeeBook1.addEmployeeBook(employee6) = " + employeeBook1.addEmployeeBook(employee6));
        System.out.println("employeeBook1.addEmployeeBook(employee7) = " + employeeBook1.addEmployeeBook(employee7));
        System.out.println("employeeBook1.addEmployeeBook(employee8) = " + employeeBook1.addEmployeeBook(employee8));
        System.out.println("employeeBook1.addEmployeeBook(employee9) = " + employeeBook1.addEmployeeBook(employee9));
        System.out.println("employeeBook1.addEmployeeBook(employee10) = " + employeeBook1.addEmployeeBook(employee10));
        System.out.println("employeeBook1.addEmployeeBook(employee11) = " + employeeBook1.addEmployeeBook(employee11));

        //Task 12
        // 1 methods
        System.out.println("Метод 1");
        employeeBook1.printListAllEmployees();

        // 2 methods
        System.out.println("Метод 2");
        employeeBook1.calcAverageSalary();

        // 3 methods
        System.out.println("Метод 3");
        employeeBook1.calcMeaningOfTaxes("PROPORTIONAL", 200_000);
        employeeBook1.calcMeaningOfTaxes("PROGRESSIVE", 150_000);
        employeeBook1.calcMeaningOfTaxes("PROGRESSIVE", 350_000);
        employeeBook1.calcMeaningOfTaxes("PROGRESSIVE", 400_000);

        // 4 methods
        System.out.println("Метод 4");
        employeeBook1.increaseSalaryInDepartment(1, 10);
        System.out.println("employeeBook1.addEmployeeBook(employee1) = " + employee1);
        System.out.println("employeeBook1.addEmployeeBook(employee6) = " + employee6);

        // 5 methods
        System.out.println("Метод 5");

        employeeBook1.printFirstEmployeeWithASalaryHagherThanIndicated(2, 150_000);

        // 6 methods
        System.out.println("Метод 6");

        employeeBook1.printFirstEmployeeWithLessSalary(200_000, 4);

        // 7 methods
        System.out.println("Метод 7");

        System.out.println("employeeBook1.findAnEmployee(employee1) = " + employeeBook1.findAnEmployee(employee1));
        System.out.println("employeeBook1.findAnEmployee(employee11) = " + employeeBook1.findAnEmployee(employee11));

        // 8 methods
        System.out.println("Метод 9");
        System.out.println("employeeBook1.findAnEmployeeByID(10) = " + employeeBook1.findAnEmployeeByID(11));

    }
}