package payroll;

public class ContractEmployee extends Employee{
	   private double hour_rate;
	   private int total_hour;
	  
	     ContractEmployee(int emp_id,String emp_name,double hour_rate,int total_hour){
		   super(emp_id,emp_name);
	    	 this.hour_rate=hour_rate;
	    	 this.total_hour=total_hour;
	     
}
		 public double calculate_salary(){
			 double sal;
			 if(total_hour>160) {
				sal=160*hour_rate+((total_hour-160)*1.5*hour_rate);
			 }
			 else {
				 sal=hour_rate*total_hour;
			 }
			return sal;
		}
		 
		 void sethourRate(double rate) {
			 this.hour_rate=rate;
		 }
		 
		 void setTotal_hour(int hour) {
			 this.total_hour=hour;
		 }
		 double gethourRate() {
			 return hour_rate;
		 }
		 int getTotal_hour() {
			 return total_hour;
		 }
			 
	}