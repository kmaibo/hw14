public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void getAllEmployees() {
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    public Employee findEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    public void findEmployeeByDepartmentAndSalary(int department, int minSalary) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null &&
                    emp.getDepartmentID() == department &&
                    emp.getSalary() > minSalary) {

                System.out.println("Найден сотрудник:");
                emp.printShortInfo();
                System.out.println("Позиция в списке: " + (i + 1));
                break;
            }
        }
    }

    public double getAverageSalary() {
        double sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                sum += emp.getSalary();
                count++;
            }
        }
        return count > 0 ? sum / count : 0;
    }

    public void calculateTaxes(String type) {
        for (Employee emp : employees) {
            if (emp != null) {
                double tax = 0;
                switch (type.toUpperCase()) {
                    case "PROPORTIONAL":
                        tax = emp.getSalary() * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (emp.getSalary() <= 150) {
                            tax = emp.getSalary() * 0.13;
                        } else if (emp.getSalary() <= 350) {
                            tax = emp.getSalary() * 0.17;
                        } else {
                            tax = emp.getSalary() * 0.21;
                        }
                        break;
                }
                System.out.println(emp.getLastName() + ": налог = " + tax);
            }
        }
    }

    public void indexSalary(int department, int percent) {
        for (Employee emp : employees) {
            if (emp != null && emp.getDepartmentID() == department) {
                emp.setSalary(emp.getSalary() * (1 + percent / 100));
            }
        }
    }

    public void findEmployeeByDepartmentAndSalary(int departmentId, double wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartmentID() == departmentId && emp.getSalary() > wage) {
                System.out.println("Найден сотрудник:");
                emp.printShortInfo();
                System.out.println("Позиция в списке: " + (i + 1));
                break;
            }
        }
    }

    public void findEmployeesBySalary(int wage, int employeeNumber) {
        int found = 0;
        int i = 0;

        while (found < employeeNumber && i < employees.length) {
            Employee emp = employees[i];
            if (emp != null && emp.getSalary() < wage) {
                emp.printShortInfo();
                found++;
            }
            i++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }

        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }
}