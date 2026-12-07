package payroll;

public class PermanentEmployee extends Employee {
	
		private double basic_salary;
		PermanentEmployee(int emp_id,String emp_name,double basic_salary){
			  super(emp_id,emp_name);
			  this.basic_salary=basic_salary;
			  
		  }
		    @Override
		   public double calculate_salary(){
			double HRA=(20.0/100)*basic_salary;
			double DA=(10.0/100)*basic_salary;
			
			return HRA+DA+basic_salary;
			 
		   }
		   void setBasicSalary(double salary) {
			   this.basic_salary=salary;
		   }
		   double getterbasicSalary() {
			   return basic_salary;
		   }
		   
	}

