public class Programmer  extends Employee{
    private String programmi;

    public Programmer(String name, int age, double salary,
                      String programmi) {
        super(name, age, salary);
        this.programmi = programmi;
    }

    public String getProgrammi() {
        return programmi;
    }

    public void setProgrammii(String programmingLanguage) {
        this.programmi = programmingLanguage;
    }

    @Override
    public void printInfo() {
        System.out.println("=== Программист ===");
        System.out.println("Аты: " + getName());
        System.out.println("Жашы: " + getAge());
        System.out.println("Айлыгы: " + getSalary());
        System.out.println("Программалоо тили: " + programmi);
    }
}
