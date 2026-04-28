public abstract class MembershipPlan implements Billable {

    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    private static final double VAT_RATE = 0.23;

    //  Constructor
    public MembershipPlan(String planCode, String clientName, int months,
                          double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    //  Getters
    public String getPlanCode()       { return planCode; }
    public String getClientName()     { return clientName; }
    public int getMonths()            { return months; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public boolean isAutoRenew()      { return autoRenew; }

    //  Abstract methods:
    public abstract String getPlanType();

    @Override
    public abstract double calculateMonthlyNetPrice();

    //  Shared logic: gross = net + 23% VAT
    @Override
    public double calculateMonthlyGrossPrice() {
        return Math.round(calculateMonthlyNetPrice() * (1 + VAT_RATE) * 100.0) / 100.0;
    }

    //  Total net value of the whole contract
    public double calculateTotalNetPrice() {
        return Math.round(calculateMonthlyNetPrice() * months * 100.0) / 100.0;
    }

    //  final: no subclass can override this
    public final void printSummary() {
        System.out.println("Plan: " + getPlanType() + " [" + planCode + "]");
        System.out.println("Client: " + clientName);
        System.out.println("Duration: " + months + " months | Auto-renew: " + autoRenew);
        System.out.println("Monthly net: " + calculateMonthlyNetPrice());
        System.out.println("Monthly gross: " + calculateMonthlyGrossPrice());
        System.out.println("Total contract net: " + calculateTotalNetPrice());
    }

    //  toString
    @Override
    public String toString() {
        return "MembershipPlan{code='" + planCode + "', client='" + clientName +
                "', type='" + getPlanType() + "', monthlyNet=" + calculateMonthlyNetPrice() + "}";
    }
}
