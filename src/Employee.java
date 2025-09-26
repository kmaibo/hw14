public class Employee {
    private static int idCounter = 1;
    private final int id;
    private String firstName;
    private String lastName;
    private String patronymic;
    private int salary;
    private int departmentID;

    public Employee(String firstName, String lastName, String patronymic, int salary, int departmentID) {
        this.id = idCounter++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        this.salary = salary;
        this.departmentID = departmentID;
    }

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getPatronymic() {
        return this.patronymic;
    }


    public int getSalary() {
        return this.salary;
    }

    public int getDepartmentID() {
        return this.departmentID;
    }


    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public double calculate() {
        return salary * 0.13;
    }

    public void indexSalary(double index) {
        salary *= (1 + index);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return Double.compare(employee.salary, salary) == 0;
    }

    @Override
    public String toString() {
        return "ID: " + id + ". ФИО: " + firstName + " " + lastName + " " + patronymic + ". Зарплата: " + salary + ". Отдел: " + departmentID;
    }

    public void printShortInfo() {
        System.out.println("ID: " + id + ". ФИО: " + firstName + " " + lastName + " " + patronymic + ". Зарплата: " + salary + ". Отдел: " + departmentID);
    }
}