//680610754 ธนภัทร ปิงแก้ว

public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test valid patient
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());


        // Test invalid patient
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0  , "X" , " ");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", invalidPt.getBMI());
        // Test valid and invalid patient
        Patient Gru = new Patient(1003 , "Juk Gru" , 2000 , 185 , 90 ,"" , "987-654-3210");
        System.out.println(Gru.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", Gru.getBMI());
    }


}
