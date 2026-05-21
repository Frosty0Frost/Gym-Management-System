
/**
 * Class GymMember is a parent class as abstract class. 
 * The constructor of this class accepts id, name, location, phone, email, gender, DOB, and membershipStartDate as parameters. 
 * Each attribute has a corresponding accessor method. 
 * 
 * @author (Sikshit Shrestha)
 * @date (2025/02/27)
 */
 
public abstract class GymMember 
{
    protected int id;
    protected String name, location, phone, email, gender, DOB, membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;

    public GymMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate) 
    {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activeStatus = false;
    }

    public abstract void markAttendance();

    public void activateMembership() 
    {
        if (!activeStatus) 
        {
            activeStatus = true;
            System.out.println("Membership activated.");
        } 
        else 
        {
            System.out.println("Membership already active.");
        }
    }

    public void deactivateMembership() 
    {
        if (activeStatus) 
        {
            activeStatus = false;
            System.out.println("Membership deactivated.");
        } 
        else 
        {
            System.out.println("Membership already inactive.");
        }
    }

    public void resetMember() 
    {
        activeStatus = false;
        attendance = 0;
        loyaltyPoints = 0;
    }

    public void display() 
    {
        System.out.printf("ID: %d\nName: %s\nLocation: %s\nPhone: %s\nEmail: %s\nGender: %s\nDOB: %s\nMembership Start: %s\nAttendance: %d\nLoyalty Points: %.2f\nStatus: %s\n",
                id, name, location, phone, email, gender, DOB, membershipStartDate, attendance, loyaltyPoints, activeStatus ? "Active" : "Inactive");
    }

    // Getters
    public int getId() 
    { 
        return id; 
    }
    
    public String getName() 
    { 
        return name; 
    }
    
    public String getLocation() 
    { 
        return location; 
    }
    
    public String getPhone() 
    { 
        return phone; 
    }
    
    public String getEmail() 
    { 
        return email; 
    }
    
    public String getGender() 
    { 
        return gender; 
    }
    
    public String getDOB() 
    { 
        return DOB; 
    }
    
    public String getMembershipStartDate() 
    { 
        return membershipStartDate; 
    }
    
    public int getAttendance() 
    { 
        return attendance; 
    }
    
    public double getLoyaltyPoints() 
    { 
        return loyaltyPoints; 
    }
    
    public boolean getActiveStatus() 
    { 
        return activeStatus; 
    }
}
