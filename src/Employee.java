import java.util.Objects;

public class Employee {

    private String surname;
    private String name;
    private String patronymic;
    private int department;
    private double salary;
    private static int idCounter = 1;
    private int id;

    public Employee(String surname, String name, String patronymic, int department, double salary) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.department = department;
        this.salary = salary;
        this.id = idCounter;
        idCounter++;
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public int getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public int getIdCounter() {
        return idCounter;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(salary, employee.salary);
    }

    @Override
    public String toString() {
        return "ID: " + id + " Ф.И.О. " + surname + " " + name + " " + patronymic + " Отдел: " + department + " ЗП: " + salary;
    }

    public void printShortInfo() {
        System.out.println("Имя: " + name + " ЗП: " + salary);
    }
}
