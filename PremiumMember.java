
/**
 * Write a description of class PremiumMember here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class PremiumMember extends GymMember 
{
    private static final double PREMIUM_CHARGE = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) 
    {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    @Override
    public void markAttendance() 
    {
        attendance++;
        loyaltyPoints += 10;
    }

    public String payDueAmount(double amount) 
    {
        if (amount <= 0) return "Invalid payment amount.";
        if (isFullPayment) return "Full payment already made.";
        if (paidAmount + amount > PREMIUM_CHARGE) return "Payment exceeds total charge.";
        paidAmount += amount;
        isFullPayment = paidAmount == PREMIUM_CHARGE;
        return String.format("Payment successful. Remaining amount: %.2f", (PREMIUM_CHARGE - paidAmount));
    }

    public String calculateDiscount() 
    {
        if (isFullPayment) 
        {
            discountAmount = PREMIUM_CHARGE * 0.10;
            return "Discount of " + discountAmount + " applied.";
        } else 
        {
            return "Full payment not made. No discount available.";
        }
    }

    public void revertPremiumMember() 
    {
        resetMember();
        personalTrainer = "";
        isFullPayment = false;
        paidAmount = 0;
        discountAmount = 0;
    }

    @Override
    public void display() 
    {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment: " + isFullPayment);
        System.out.printf("Remaining Amount: %.2f\n", (PREMIUM_CHARGE - paidAmount));
        if (isFullPayment) 
        {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }

    // Getters
    public String getPersonalTrainer() 
    { 
        return personalTrainer; 
    }
    
    public boolean getIsFullPayment() 
    { 
        return isFullPayment; 
    }
    
    public double getPaidAmount() 
    { 
        return paidAmount; 
    }
    
    public double getDiscountAmount() 
    { 
        return discountAmount; 
    }
    
    public static double getPremiumCharge() 
    { 
        return PREMIUM_CHARGE; 
    }
}


