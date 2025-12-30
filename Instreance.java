package HospitalManagementSystem;

public abstract class Instreance {
    private String policyId;
    private int premiumAmount;
    private PolicyHolder policyHolder;

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public int getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(int premiumAmount) {
        this.premiumAmount = premiumAmount;
    }
    public void activatePolicy(int years){
        // this.premiumAmount=premiumAmount* years;
        this.premiumAmount = years * this.premiumAmount;
        System.out.println("Premium Amount: "+this.premiumAmount);
    }
    public PolicyHolder getPolicyHolder() {
        return policyHolder;
    }

    public void setPolicyHolder(PolicyHolder policyHolder) {
        this.policyHolder = policyHolder;
    }
}
