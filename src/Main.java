void main() {
  Company company = new Company("IT Company", 10);

  Programmer p1 =
          new Programmer("Альбина", 24, 80000, "Java");

  Programmer p2 =
          new Programmer("Нурайым", 22, 75000, "Python");

  Manager manager =
          new Manager("Азиз", 30, 95000, 12);

  company.addEmployee(p1);
  company.addEmployee(p2);
  company.addEmployee(manager);

  System.out.println("Баштапкы маалымат:");
  company.printAllEmployees();

  p1.Salary(10000);

  System.out.println("Айлык көбөйгөндөн кийин:");
  p1.printInfo();

  System.out.println("\nБардык айлыктардын суммасы: "
          + company.calculateTotalSalary());
}


