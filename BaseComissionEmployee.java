public class BaseComissionEmployee extends ComissionEmployee{
    private double baseSalary;
    
    public BaseComissionEmployee(String firstName, String lastName, String socialSecurityNumber, double sales, double comission, double baseSalary){
        super(firstName, lastName, socialSecurityNumber, sales, comission);
        this.baseSalary = baseSalary;
    }
    
    public void setBaseSalary(double baseSalary){
        this.baseSalary = baseSalary;
    }
    
    public double getBaseSalary(){
        return baseSalary;
    }
    
    @Override
    public double earnings(){
        return baseSalary + super.earnings();
    }
    
    @Override
    public String toString(){
        return String.format("%s%nBase Salary: %.2f%n", super.toString(), getBaseSalary());
    }
}