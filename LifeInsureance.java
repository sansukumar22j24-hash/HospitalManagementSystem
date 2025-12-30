package HospitalManagementSystem;

public class LifeInsureance  extends Instreance{
    /*here i created the instance variables
     * policyId,premiumAmount and creates the getters & setter for that variables
     * instance methods called activatePolicy(),terminatePolicy(),freeHealthCheckup();
     *
     *
     * */


public LifeInsureance(){

}
public LifeInsureance(String policyId,int premiumAmount){
    this.setPolicyId(policyId);
    this.setPremiumAmount(premiumAmount);
}
    public void terminatePolicy(){
        System.out.println("Policy Terminated");
    }
    public void familyCoverage(){
        System.out.println("Family Coverage Enabled");
    }

}
