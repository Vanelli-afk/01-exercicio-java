public class ComissionEmployee extends Employee {
    private double sales;
    private double comission;
    
    public ComissionEmployee(String firstName, String lastName, String socialSecurityNumber, double sales, double comission){
        super(firstName, lastName, socialSecurityNumber);
        this.sales = sales;
        this.comission = comission;
    }
    
    public void setSales(double sales){
        this.sales = sales;
    }
    
    public void setComission(double comission){
        this.comission = comission;
    }
    
    public double getSales(){
        return sales;
    }
    
    public double getComission(){
        return comission;
    }
    
    public double earnings(){
        return sales * comission;
    }
    
    @Override
    public String toString(){
        return String.format("%s | Total Earnings: %.2f (Sales %.2f + Comission %.2f)%n", super.toString(), earnings(), getSales(), getComission());
    }
}

public class Employee {
    private String firstName;
    private String lastName;
    private final String socialSecurityNumber;
    
    public Employee(String firstName, String lastName, String socialSecurityNumber){
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
    }
    
    public void setFirstName(String name){
        this.firstName = name;
    }
    
    public void setLastName(String name){
        this.lastName = name;
    }
    
    public String getFirstName(){
        return firstName;
    }
    
    public String getLastName(){
        return lastName;
    }
    
    public String getSocialSecurityNumber(){
        return socialSecurityNumber;
    }
    
    @Override
    public String toString(){
        return String.format("Employee %s %s | SSN: %s", firstName, lastName, socialSecurityNumber);
    }
}

public class ComissionEmployee extends Employee {
    private double sales;
    private double comission;
    
    public ComissionEmployee(String firstName, String lastName, String socialSecurityNumber, double sales, double comission){
        super(firstName, lastName, socialSecurityNumber);
        this.sales = sales;
        this.comission = comission;
    }
    
    public void setSales(double sales){
        this.sales = sales;
    }
    
    public void setComission(double comission){
        this.comission = comission;
    }
    
    public double getSales(){
        return sales;
    }
    
    public double getComission(){
        return comission;
    }
    
    public double earnings(){
        return sales * comission;
    }
    
    @Override
    public String toString(){
        return String.format("%s | Total Earnings: %.2f (Sales %.2f + Comission %.2f)%n", super.toString(), earnings(), getSales(), getComission());
    }
}