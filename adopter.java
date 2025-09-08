
Adopter.java

package petsheltersystem;

public class Adopter {
 private int adopterId;
 private String name;
 private String phone;
 private String preferences; 
 private boolean approved;

 public Adopter(int adopterId, String name, String phone, String preferences) {
     this.adopterId = adopterId;
     this.name = name;
     this.phone = phone;
     this.preferences = preferences;
     this.approved = false;
 }


 public int getAdopterId() 
 { 
	 return adopterId; 
	 }
 public String getName() 
 { 
	 return name;
	 }
 public String getPhone() 
 { 
	 return phone;
	 }
 public String getPreferences() 
 { 
	 return preferences;
	 }
 public boolean isApproved() 
 { 
	 return approved;
	 }

 public void approve()
 { 
	 this.approved = true;
	 }

 public void displayProfile() {
     System.out.println(" Adopter = ID: " + adopterId + ", Name: " + name + ", Phone: " + phone +
             ", Preferences: " + preferences + ", Approved: " + approved );
 }
}

