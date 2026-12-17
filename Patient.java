//680610754 ธนภัทร ปิงแก้ว

public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, O, AB with optional +/-)
    private String phoneNumber; // patient's phone number (XXX-XXX-XXXX)


    public boolean validateNameLength(String name){
        return (name.length() <= 30); // name length must be less than 30 characters
    }
    // check that blood group is A, B, O, or AB (with optional + or -)
    public boolean validateBloodGroup(String bloodGroup) {
        return bloodGroup != null && (
                bloodGroup.equals("A") || bloodGroup.equals("B") ||
                        bloodGroup.equals("O") || bloodGroup.equals("AB") ||
                        bloodGroup.equals("A+") || bloodGroup.equals("A-") ||
                        bloodGroup.equals("B+") || bloodGroup.equals("B-") ||
                        bloodGroup.equals("O+") || bloodGroup.equals("O-") ||
                        bloodGroup.equals("AB+") || bloodGroup.equals("AB-")
        );
    }
    // check that phone number matches XXX-XXX-XXXX format
    public boolean validatephonenumber(String phoneNumber){
        return phoneNumber != null && phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}");
    }
    // parameterized constructor to initialize patient data with validation
    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = id;
        if (validateNameLength(name))
            this.name = name;
        else
            this.name = "Unknown";

        if(birthYear <= 2026) //this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; //assume that default birthyear is 2000

        if(30 <= height && height <= 300) // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height

        if(0.5 <= weight && weight <= 500) //Thai weight range 0.5 - 500 kg
            this.weight = weight; //average Thai height
        else
            this.weight = 60;
        if (validateBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup;
        else
            this.bloodGroup = "Unknown"; // default blood group if invalid

        if (validatephonenumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown"; // default phone number if invalid
    }

    public Patient(){
        this(999, "Unknown", 2026, 160 ,60 , "Unknown" , "Unknown");
    }

    public double getWeight() {
        return weight;
    }
    public double getHeight() {
        return height;
    }
    public int getBirthYear() {
        return birthYear;
    }
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // calculate patient's age based on currentYear
    public int getAge(int currentYear) {
        if (currentYear >= birthYear) { // check if currentYear is valid (not before birthYear)
            return currentYear - birthYear;
        }
        return -1; // return -1 if currentYear is invalid
    }

    // calculate patient's BMI: weight (kg) / (height (m))^2
    public double getBMI() {
        double heightInMeters = height * 0.01; // convert height from cm to meters
        return weight / (heightInMeters * heightInMeters);
    }

    // return formatted patient information
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient BloodGroup: " + bloodGroup + "\n" +
                "Patient PhoneNumber: " + phoneNumber;
    }
}
