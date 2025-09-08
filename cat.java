
Cat.java

package petsheltersystem;


class Cat extends Animal {
    private String color;
    private String temperament;

    public Cat(int animalId, String name, int age, String healthStatus, String color, String temperament) 
    {
        super(animalId, name, "Cat", age, healthStatus);
        this.color = color;
        this.temperament = temperament;
    }

    @Override
    public void displayProfile() {
        System.out.println("Cat [ID: " + animalId + ", Name: " + name + ", Color: " + color +
                ", Age: " + age + ", Health: " + healthStatus + ", Temperament: " + temperament +
                ", Adopted: " + adopted + "]");
    }

    public String getColor()
    { 
    	return color; 
    	}
    public String getTemperament()
    { 
    	return temperament; 
    	}
}