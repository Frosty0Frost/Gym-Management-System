/**
 * Write a description of class RegularMember here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class RegularMember extends GymMember 
{
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    public RegularMember(int id, String name, String location, String phone, String email,
                         String gender, String DOB, String membershipStartDate, String referralSource) 
                         {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.referralSource = referralSource;
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.plan = "basic";
        this.price = 6500; // Default price for basic plan
    }

    @Override
    public void markAttendance() 
    {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) 
        {
            isEligibleForUpgrade = true;
        }
    }

    public double getPlanPrice(String plan) 
    {
        switch (plan.toLowerCase()) 
        {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1;
        }
    }

    public String upgradePlan(String newPlan) 
    {
        if (!isEligibleForUpgrade) 
        {
            return "Upgrade not allowed. Attendance limit not reached.";
        }
        
        if (newPlan.equalsIgnoreCase(plan)) 
        {
            return "You are already on the selected plan.";
        }
        
        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) 
        {
            return "Invalid plan selected.";
        }
        
        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded to " + newPlan + " successfully.";
    }

    public void revertRegularMember(String reason) 
    {
        resetMember();
        isEligibleForUpgrade = false;
        removalReason = reason;
        plan = "basic";
        price = 6500;
    }

    @Override
    public void display() 
    {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) 
        {
            System.out.println("Removal Reason: " + removalReason);
        }
    }

    public boolean getIsEligibleForUpgrade() 
    {
        return isEligibleForUpgrade;
    }

    public String getReferralSource() 
    {
        return referralSource;
    }

    public String getPlan() 
    {
        return plan;
    }

    public double getPrice() 
    {
        return price;
    }

    public String getRemovalReason() 
    {
        return removalReason;
    }
}
