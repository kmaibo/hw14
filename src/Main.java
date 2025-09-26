public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        Employee emp1 = new Employee("Иван", "Петров", "Сергеевич", 200, 1);
        Employee emp2 = new Employee("Анна", "Иванова", "Михайловна", 300, 2);
        Employee emp3 = new Employee("Петр", "Сидоров", "Алексеевич", 150, 3);
        Employee emp4 = new Employee("Мария", "Козлова", "Владимировна", 400, 4);
        Employee emp5 = new Employee("Сергей", "Васильев", "Олегович", 250, 5);
        Employee emp6 = new Employee("Елена", "Морозова", "Андреевна", 350, 1);
        Employee emp7 = new Employee("Дмитрий", "Николаев", "Павлович", 180, 2);
        Employee emp8 = new Employee("Ольга", "Андреева", "Игоревна", 450, 3);
        Employee emp9 = new Employee("Александр", "Королев", "Викторович", 220, 4);
        Employee emp10 = new Employee("Татьяна", "Смирнова", "Дмитриевна", 320, 5);

        System.out.println("Добавление сотрудников:");
        System.out.println("emp1: " + book.addEmployee(emp1));
        System.out.println("emp2: " + book.addEmployee(emp2));
        System.out.println("emp3: " + book.addEmployee(emp3));
        System.out.println("emp4: " + book.addEmployee(emp4));
        System.out.println("emp5: " + book.addEmployee(emp5));
        System.out.println("emp6: " + book.addEmployee(emp6));
        System.out.println("emp7: " + book.addEmployee(emp7));
        System.out.println("emp8: " + book.addEmployee(emp8));
        System.out.println("emp9: " + book.addEmployee(emp9));
        System.out.println("emp10: " + book.addEmployee(emp10));

        System.out.println("Список всех сотрудников:");
        book.getAllEmployees();

        System.out.println("Средняя зарплата: " + book.getAverageSalary());

        System.out.println("Расчет налогов (пропорциональный):");
        book.calculateTaxes("PROPORTIONAL");

        System.out.println("Расчет налогов (прогрессивный):");
        book.calculateTaxes("PROGRESSIVE");

        System.out.println("Индексация зарплат отдела 1 на 10%:");
        book.indexSalary(1, 10);

        System.out.println("Поиск сотрудника отдела 2 с зарплатой > 200:");
        book.findEmployeeByDepartmentAndSalary(2, 200);

        System.out.println("Поиск первых 2 сотрудников с зарплатой < 300:");
        book.findEmployeesBySalary(300, 2);

        System.out.println("Проверка наличия сотрудника с зарплатой 200:");
        System.out.println(book.containsEmployee(new Employee("", "", "", 200, 0)));
    }
}