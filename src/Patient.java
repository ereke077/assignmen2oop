public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidMoney(outstandingBalance) ? outstandingBalance : 0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    private boolean isValidPositiveAmount(double value) {
        return Double.isFinite(value) && value > 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveAmount(amount)) {
            return false;
        }
        double updated = outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient [ID=" + id + "] " + getName() + ", Age: " + getAge()
                + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient | " + super.toString()
                + " | Diagnosis: " + diagnosis + " | Balance: " + outstandingBalance;
    }
}