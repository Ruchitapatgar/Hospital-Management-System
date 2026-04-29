abstract class Staff {
    protected String name;
    protected int id;

    // Constructor
    public Staff(String name, int id) {
        this.name = name;
        this.id = id;
    }


    abstract void displayDetails();
}

class Doctor extends Staff {
    private String specialization;

    public Doctor(String name, int id, String specialization) {
        super(name, id);
        this.specialization = specialization;
    }

    @Override
    void displayDetails() {
        System.out.println("Doctor Details:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Specialization: " + specialization);
        System.out.println();
    }
}

class Nurse extends Staff {
    private String shift;

    public Nurse(String name, int id, String shift) {
        super(name, id);
        this.shift = shift;
    }

    @Override
    void displayDetails() {
        System.out.println("Nurse Details:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Shift: " + shift);
        System.out.println();
    }
}


public class HospitalManagementSystem {
    public static void main(String[] args) {

        Staff s1 = new Doctor("Dr. Anjali", 101, "Cardiology");
        Staff s2 = new Nurse("leelu", 201, "Night");

        s1.displayDetails(); 
        s2.displayDetails();
    }
}