public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = isValidMoney(salary) ? salary : 0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization.trim();
        return true;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (!isValidMoney(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor [ID=" + id + "] " + getName() + ", Age: " + getAge()
                + ", Specialization: " + specialization + ", Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor | " + super.toString()
                + " | Specialization: " + specialization + " | Salary: " + salary;
    }
}