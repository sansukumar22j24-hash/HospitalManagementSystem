package HospitalManagementSystem;

public class HealthInsurence extends Instreance {
    /*here i created the instance variables
    * policyId,premiumAmount and creates the getters & setter for that variables
    * instance methods called activatePolicy(),terminatePolicy(),freeHealthCheckup();
    *
    *
    * */
//    private String policyId;
//    private int premiumAmount;
//    private PolicyHolder policyHolder;
    public HealthInsurence(){

    }
    public HealthInsurence(String policyId, int premiumAmount){
        this.setPremiumAmount(premiumAmount);
        this.setPolicyId(policyId);
    }
    public void terminatePolicy(){
        System.out.println("Policy Terminated");
    }
    public void freeHealthCheckup(){
        System.out.println("Free Health Checkup Added");
    }

}
