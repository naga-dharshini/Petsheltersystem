
ShelterService.java


package petsheltersystem;

	import java.util.*;

	class ShelterService {
	    private List<Animal> animals = new ArrayList<>();
	    private List<Adopter> adopters = new ArrayList<>();
	    private List<String> adoptionLogs = new ArrayList<>();

	    public void intake(Animal animal) {
	        animals.add(animal);
	        System.out.println("Intake completed: " + animal.getName());
	       
	    }
	  
	    public void registerAdopter(Adopter adopter) {
	        adopter.approve();
	        adopters.add(adopter);
	        System.out.println("Adopter registered: " + adopter.getName());
	    }

	    public Animal matchAdopter(Adopter adopter) {
	        for (Animal a : animals) {
	            if (!a.isAdopted() && a.getSpecies().equalsIgnoreCase(adopter.getPreferences())) {
	                return a;
	            }
	        }
	        return null;
	    }

	    public Animal matchAdopter(String species, String breed) {
	        for (Animal a : animals) {
	            if (!a.isAdopted() && a.getSpecies().equalsIgnoreCase(species)) {
	                if (a instanceof Dog && ((Dog) a).getBreed().equalsIgnoreCase(breed)) {
	                    return a;
	                }
	            }
	        }
	        return null;
	    }

	    public Animal matchAdopter(String species, int minAge, int maxAge) {
	        for (Animal a : animals) {
	            if (!a.isAdopted() && a.getSpecies().equalsIgnoreCase(species)
	                    && a.getAge() >= minAge && a.getAge() <= maxAge) {
	                return a;
	            }
	        }
	        return null;
	    }


	    public void vaccinate(Animal animal) {
	        animal.setHealthStatus("Vaccinated");
	        System.out.println(animal.getName() + " vaccinated.");
	    }

	    
	    public void adopt(Animal animal, Adopter adopter) {
	        if (!animal.isAdopted() && adopter.isApproved()) {
	            animal.setAdopted(true);
	            adoptionLogs.add( adopter.getName() + " adopted " + animal.getName());
	            System.out.println(" Adoption successful: " + adopter.getName() + " adopted " + animal.getName());
	        } else {
	            System.out.println("Adoption failed!");
	        }
	    }

	   
	    public void showAnimals() {
	    	System.out.println("------------------");
	        System.out.println("\n Animals in Shelter");
	        for (Animal a : animals) {
	            a.displayProfile(); 
	        }
	    }

	    public void showAdoptionLogs() {
	    	System.out.println("-------------------");
	        System.out.println("\n Adoption Logs");
	        for (String log : adoptionLogs) {
	            System.out.println(log);
	        }
	    }
	    
	    public void showAdopters() {
	    	System.out.println("--------------------");
	        System.out.println("\n Registered Adopters");
	        for (Adopter adopter : adopters) {
	            adopter.displayProfile();
	        }
	    }
	}

