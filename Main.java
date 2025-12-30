package HospitalManagementSystem;

public class Main {


    public static void main(String[] args) {
        //1.class created PolicyHolder
        PolicyHolder policyHolder= new PolicyHolder();
        //going to the policy contract and it asking that what setpolicytpe in the parameter and i passing the string to the
        // method
        policyHolder.setPolicyType("HealthInsurance");
        //setting the year in the policy object inside the setyears()method
        policyHolder.setYears(3);
// crecking  the polycy cype with the given type
        if (policyHolder.getPolicyType() == "HealthInsurance") {
            // creating the healthinsuarance object inside the block because the variabe is local to that block i dont wn=ant to acccess my local variable outside the block

            HealthInsurence healthInsurence=new HealthInsurence();
            //using the address go to insde object of that method  setpolicyid() it asks the value in the parameter to send the value so i send the "123A"
            healthInsurence.setPolicyId("123A");
            // now i set the amount to 4000
            healthInsurence.setPremiumAmount(4000);
            //simply calling the java to execute the println statement
            System.out.println("===== POLICY HOLDER 1: HEALTH =====");
            System.out.println("Policy Activated");
            // inside the method
            healthInsurence.activatePolicy(policyHolder.getYears());

            //healthInsurence.activatePolicy(policyHolder.getYears());
            healthInsurence.freeHealthCheckup();
            healthInsurence.terminatePolicy();
        }
        System.out.println();
        {
        PolicyHolder policyHolder2= new PolicyHolder("LifeInsuarance",5);

        if(policyHolder2.getPolicyType()=="LifeInsuarance"){
            LifeInsureance lifeInsureance= new LifeInsureance();
            lifeInsureance.setPolicyId("123AA");
            lifeInsureance.setPremiumAmount(7000);
            lifeInsureance.setPolicyHolder(policyHolder2);
            System.out.println("===== POLICY HOLDER 2: LIFE =====");
            System.out.println("Policy Activated");
            lifeInsureance.activatePolicy(policyHolder2.getYears());
            policyHolder2.setLifeInsureance(lifeInsureance);
            lifeInsureance.familyCoverage();
            lifeInsureance.terminatePolicy();
        }
        int a= policyHolder2.getLifeInsureance().getPremiumAmount();
            System.out.println(a);

    }
    }
}
