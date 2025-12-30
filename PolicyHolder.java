package HospitalManagementSystem;

public class PolicyHolder {
    private String policyId;
    private int premiumAmount;
    private String policyType;
    private int  years;

    private LifeInsureance lifeInsureance;
    private HealthInsurence healthInsurence;


    public  PolicyHolder(){}
    public PolicyHolder(String policyType,int years){
        this.policyType=policyType;
        this.years=years;
    }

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

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public LifeInsureance getLifeInsureance() {
        return lifeInsureance;
    }

    public void setLifeInsureance(LifeInsureance lifeInsureance) {
        this.lifeInsureance = lifeInsureance;
    }

    public HealthInsurence getHealthInsurence() {
        return healthInsurence;
    }

    public void setHealthInsurence(HealthInsurence healthInsurence) {
        this.healthInsurence = healthInsurence;
    }
}
