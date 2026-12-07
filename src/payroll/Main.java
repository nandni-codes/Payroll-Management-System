package payroll;
import java.util.Scanner;
import java.io.IOException;
import java.util.ArrayList;
public class Main {

	public static void main(String[] arg) {
		Employee emp_search;
		int id;
		ArrayList <Employee> arr=new ArrayList<>();
		try {
		    EmployeeFileHandler.loadEmployee(arr);
		    System.out.println("Employee records loaded successfully.");
		}
		catch(IOException e) {
		    System.out.println("No previous employee records found.");
		}
		Scanner d=new Scanner(System.in);
		System.out.println("----WELCOME------");
		while(true) {
		System.out.println("Enter 1 for add Permanent Employee");
		System.out.println("Enter 2 for add Contract Employee");
		System.out.println("Enter 3 to display all employee");
		System.out.println("Enter 4 for exit");
		System.out.println("Enter 5 for search by employee ID:");
		System.out.println("Enter 6 for delete an employee status:");
		System.out.println("Enter 7 for update the employee status:");
		System.out.print("Now,Enter your choice");
		int choice=d.nextInt();
		switch(choice) {
		case 1:
			
			System.out.println("Enter the detail for the permanent Employee");
		    System.out.print("Enter the employee id:");
		    id=d.nextInt();
		    d.nextLine();
		    while(searchById(arr,id)!=null) {
		    	System.out.println("This id is already exist..pls enter te another one.");
		    	 System.out.print("Enter the employee id:");
				    id=d.nextInt();
				    d.nextLine();
		     }
		    System.out.print("Enter the employee name:");
		    String name=d.nextLine();
			System.out.print("Enter the basic salary: ");
			double sal_basic=d.nextDouble();
			Employee obj1=new PermanentEmployee(id,name,sal_basic);
			arr.add(obj1);
			System.out.println("Employee is successfully added");
			try {
			    EmployeeFileHandler.saveEmployees(arr);
			}
			catch(IOException e) {
			    System.out.println("Error while saving employee records");
			}
			break;
			
		
		case 2:
			System.out.println("Enter the detail for the Contract Employee");
		    System.out.print("Enter the employee id:");
		    id=d.nextInt();
		    d.nextLine();
		    while(searchById(arr,id)!=null) {
		    	System.out.println("This id is already exist..pls enter te another one.");
		    	System.out.print("Enter the employee id:");
				 id=d.nextInt();
				  d.nextLine();
		    }
		    System.out.print("Enter the employee name:");
		    name=d.nextLine();
		    System.out.print("Enter the hour rate: ");
		    double hour_rate=d.nextDouble();
			System.out.print("Enter the total working hour: ");
			int total_hour=d.nextInt();
			Employee obj2=new ContractEmployee(id,name,hour_rate,total_hour);
			arr.add(obj2);
			System.out.println("Employee is successfully added");
			try {
			    EmployeeFileHandler.saveEmployees(arr);
			}
			catch(IOException e) {
			    System.out.println("Error while saving employee records");
			}
			break;
		case 3:
			if(arr.isEmpty()) {
				System.out.println("No employee record found");
			
			}
			else{
				for(Employee e:arr) {
			displayPayroll(e);
				}
			}
			break;
		case 4:
			System.exit(0);
		case 5:
			System.out.println("Enter the employee id for search the record of the employee:");
			int e_id=d.nextInt();
			emp_search=searchById(arr,e_id);
			displayPayroll(emp_search);
			break;
		case 6:
			System.out.print("Enter the employee id to be deleted:");
		    id=d.nextInt();
		    d.nextLine();
			if((searchById(arr,id))==null) {
				System.out.println("Employee id not found");
				break;
			}
			emp_search=searchById(arr,id);
			System.out.println("This emplyee details is been deleting");
			displayPayroll(emp_search);
			arr.remove(emp_search);
			try {
			    EmployeeFileHandler.saveEmployees(arr);
			}
			catch(IOException e) {
			    System.out.println("Error while saving employee records");
			}
			break;
		case 7:
			System.out.print("Enter the employee id to be updated:");
		    id=d.nextInt();
		    d.nextLine();
		    UpdatedById(arr,id);
		    try {
		        EmployeeFileHandler.saveEmployees(arr);
		    }
		    catch(IOException e) {
		        System.out.println("Error while saving employee records");
		    }
			break;
		default:
			System.out.println("You,Enter the wrong choice");	
			
	}
		}
		}

// display employee record
	static void displayPayroll(Employee e) {
	 if(e==null) {
		 System.out.println("No,records found");
		 return;
	 }
		double  bonus=0;
		double sal=e.calculate_salary();
		System.out.println("Employee id : "+e.getEmpId());
		System.out.println("Employee name : "+e.getEmpname());
		System.out.println("Employee basic salary :"+e.calculate_salary());
		if(sal>=50000) {
			System.out.println("HIGH SALARY");
			bonus=bonus+((10.0/100) * sal);
		}
		else{
			System.out.println("NORMAL SALARY");
			bonus=bonus+((5.0/100)*sal);
		}
		System.out.printf("BOUNCE:%.2f%n",bonus);
	    System.out.printf("Final salary of the employee is: %.2f%n",(sal+bonus));
}
	
// this is an search function
	static Employee searchById(ArrayList<Employee> arr,int id) {
		if(arr.isEmpty()) {
			return null;
		}
		for(Employee s:arr) {
			if(s.getEmpId()==id) {
				return s;
			}
		}
		return null;
	}
	
	static void UpdatedById(ArrayList<Employee> arr, int id) {
		String new_name;
		double new_hour_rate,new_basic_sal;
		int new_total_hour;
		Scanner sc=new Scanner(System.in);
		Employee e=searchById(arr,id);
		if(e==null) {
			System.out.println("Employee id Not found");
			return ;
		}
		else {
			System.out.println("Employee Found!");	
		}
		if (e instanceof PermanentEmployee) {
			 PermanentEmployee pe = (PermanentEmployee) e;
			System.out.println("1. Updated Name:");
			System.out.println("2. Updated Basic Salary:");
			System.out.println("3. Updated Both");
			System.out.println(" Enter your choice:");
			int choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:
				System.out.println("Enter the new name:");
				new_name=sc.nextLine();
				e.setEmpname(new_name);
				break;
			case 2:
				System.out.println("Enter the new basic salary:");
				 new_basic_sal=sc.nextDouble();
				 pe.setBasicSalary(new_basic_sal);
				break;
			case 3:
				System.out.println("Enter the new name:");
				new_name=sc.nextLine();
				e.setEmpname(new_name);
				System.out.println("Enter the new basic salary:");
				 new_basic_sal=sc.nextDouble();
				 pe.setBasicSalary(new_basic_sal);
				break;
			default:
				System.out.println("You,Enter the wrong choice:");
			}
		}
		else {
			ContractEmployee pe = (ContractEmployee) e;
			System.out.println("1. Updated Name:");
			System.out.println("2. Hour rate:");
			System.out.println("3. Total Hour:");
			System.out.println("4. Update ALL");
			System.out.println("Now,Enter your choice:");
			int choice=sc.nextInt();
			sc.nextLine();
			switch(choice){
			case 1:
				System.out.println("Enter the new name:");
				new_name=sc.nextLine();
				e.setEmpname(new_name);
				break;
			case 2:
				System.out.println("Enter the new hour rate:");
				new_hour_rate=sc.nextDouble();
				pe.sethourRate(new_hour_rate);
				break;
			case 3:
				System.out.println("Enter the new total hour:");
				new_total_hour=sc.nextInt();
				pe.setTotal_hour(new_total_hour);
				break;
			case 4:
				System.out.println("Enter the new name:");
				new_name=sc.nextLine();
				e.setEmpname(new_name);
				System.out.println("Enter the new hour rate:");
				new_hour_rate=sc.nextDouble();
				pe.sethourRate(new_hour_rate);
				System.out.println("Enter the new total hour:");
				new_total_hour=sc.nextInt();
				pe.setTotal_hour(new_total_hour);
				break;
			default:
				System.out.println("You,Enter the wrong choice");
			}
			
			
		}
		
		
	}
	
	
}
