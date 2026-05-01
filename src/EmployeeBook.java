public class EmployeeBook {

    private Employee[] employees;
    private int size;

    public EmployeeBook() {
        this.employees = new Employee[10];
    }

    //Печать всез сотрудников
    public void printListAllEmployees() {

        for (Employee employee : employees) {
            if (employee == null) {
                return;
            }
            System.out.println(employee);
        }
    }

    //Подсчитать среднее значение ЗП
    public void calcAverageSalary() {
        double sum = 0;

        for (Employee employee : employees) {

            if (employee == null) {
                return;
            } else {
                sum += employee.getSalary();
            }
        }

        double averageSalary = sum / size;
        System.out.println("Среднее значение зарплат = " + averageSalary + " рублей.");
    }

    //Вывод значения налогов
    public void calcMeaningOfTaxes(String taxesName, double salary) {

        double precent;

        switch (taxesName) {
            case "PROPORTIONAL":
                precent = 13 / 100d;
                break;
            case "PROGRESSIVE":
                if (salary > 0 && salary <= 150_000) {
                    precent = 13 / 100d;
                    break;
                } else if (salary <= 350_000) {
                    precent = 17 / 100d;
                    break;
                } else {
                    precent = 21 / 100d;
                    break;
                }
            default:
                throw new IllegalArgumentException("Введины не корректные данные, введите PROPORTIONAL или PROGRESSIVE");
        }

        double taxes = salary * precent;
        System.out.println("При ЗП сотрудника - " + salary + " его налог составляет - " + taxes);
    }

    //Проиндексировать зарплату всех сотрудников одного отдела
    public void increaseSalaryInDepartment(int department, double present) {
        for (int index = 0; index < employees.length; index++) {
            if (employees[index].getDepartment() == department) {
                employees[index].setSalary(employees[index].getSalary() * (1 + (present / 100d)));
            } else {
                continue;
            }
        }
    }

    public void printFirstEmployeeWithASalaryHagherThanIndicated(int department, double salary) {
        for (int index = 0; index < employees.length; index++) {
            if (employees[index].getDepartment() == department && employees[index].getSalary() > salary) {
                System.out.println("ID - " + employees[index].getId());
                employees[index].printShortInfo();
                break;
            } else {
                continue;
            }
        }
    }

    public void printFirstEmployeeWithLessSalary(double wage, int employeeNumber) {
        int index = 0;
        int employeeNumberCounter = 0;
        while (index < employees.length) {

            if (employeeNumberCounter == employeeNumber) {
                break;
            } else if (employees[index].getSalary() < wage) {
                System.out.println(employees[index]);
                employeeNumberCounter++;
                index++;
            } else {
                index++;
                continue;
            }

        }

    }

    public boolean findAnEmployee(Employee employee) {

        for (int index = 0; index < employees.length; index++) {

            if (employees[index] != null && employees[index].equals(employee)) {
                return true;
            }

        }

        return false;
    }

    //Task 9
    public boolean addEmployeeBook(Employee employee) {

        for (int index = 0; index < employees.length; index++) {

            if (employees[index] == null) {
                employees[index] = employee;
                return true;
            }

        }

        return false;
    }

    //Task 10
    public Employee findAnEmployeeByID(int id) {

        for (int index = 0; index < employees.length; index++) {

            if (employees[index] != null && employees[index].getId() == id) {
                return employees[index];
            }
        }
        return null;
    }
}
