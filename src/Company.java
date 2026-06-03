public class Company {
    private String companyName;
    private Employee[] employees;
    private int count;

    public Company(String companyName, int size) {
        this.companyName = companyName;
        employees = new Employee[size];
        count = 0;
    }

    public void addEmployee(Employee employee) {
        if (count < employees.length) {
            employees[count++] = employee;
        }
    }

    public void printAllEmployees() {
        System.out.println("\n=== " + companyName + " ===");

        for (int i = 0; i < count; i++) {
            employees[i].printInfo();
            System.out.println();
        }
    }

    public double calculateTotalSalary() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += employees[i].getSalary();
        }

        return total;
    }
}
