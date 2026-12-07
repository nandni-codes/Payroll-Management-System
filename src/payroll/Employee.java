package payroll;

public abstract class Employee{
	private int emp_id;
	private String emp_name;
	
	Employee(int emp_id,String emp_name){
		this.emp_id=emp_id;
		this.emp_name=emp_name;
	}
	
	void setEmpID(int id) {
		this.emp_id=id;
	}
	
	int  getEmpId() {
		return this.emp_id;
	}
	
	void setEmpname(String name) {
		this.emp_name=name;
	}
	
	String  getEmpname() {
		return this.emp_name;
	}
	
	public abstract double calculate_salary();
	
}
