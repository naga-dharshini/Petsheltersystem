


ShelterAppMain.java


package petsheltersystem;

public class ShelterAppMain {
    public static void main(String[] args) {
        ShelterService service = new ShelterService();


Animal d1 = new Dog(1, "Buddy", 2, "Healthy", "Labrador", "Friendly");
Animal d2 = new Dog(2, "Rocky", 3, "Healthy", "Beagle", "Energetic");
Animal c1 = new Cat(3, "Misty", 1, "Healthy", "White", "Calm");

service.intake(d1);
service.intake(d2);
service.intake(c1);

Adopter a1 = new Adopter(101, "Alice", "9876543210", "Dog");
Adopter a2 = new Adopter(102, "Bob", "9876543220", "Cat");

service.registerAdopter(a1);
service.registerAdopter(a2);

Animal match1 = service.matchAdopter(a1);
if (match1 != null) {
    service.vaccinate(match1);
    service.adopt(match1, a1);
}

Animal match2 = service.matchAdopter("Cat", 0, 5);
if (match2 != null) {
    service.vaccinate(match2);
    service.adopt(match2, a2);
}

service.showAnimals();
service.showAdoptionLogs();
service.showAdopters();
}
}