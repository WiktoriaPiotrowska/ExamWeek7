package ATU.Week2;

public class Customer {
    int customerld;
    String name;
    String email;
    String phoneNumber;

    public Customer(){
        System.out.println("Please enter name");
    }

    public Customer(int customerld, String name, String email, String phoneNumber) { // Strings allow Customer to input information
        this.customerld = customerld;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }


    public void setCustomerld(int customerld){
        this.customerld = customerld;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setEmail(String email){
        this.email = email;
    }

   public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
   }

}
