package payroll;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
public class EmployeeFileHandler {

	static void saveEmployees(ArrayList<Employee> arr) throws IOException  {
		FileWriter fw=new FileWriter("employee.txt");
		for(Employee e:arr) {
			if(e instanceof PermanentEmployee) {
				PermanentEmployee pe=(PermanentEmployee)e;
				fw.write("P,"+pe.getEmpId()+","+pe.getEmpname()+","+pe.getterbasicSalary()+"\n");
			}
			else if(e instanceof ContractEmployee) {
				ContractEmployee ce=(ContractEmployee)e;
				fw.write("C,"+ce.getEmpId()+","+ce.getEmpname()+","+ce.gethourRate()+","+ce.getTotal_hour()+"\n");
			}
		}
		fw.close();
	}
	static void loadEmployee(ArrayList<Employee> arr) throws IOException{
		FileReader fr=new FileReader("employee.txt");
		BufferedReader br=new BufferedReader(fr);
		String line;
		
		while((line=br.readLine())!=null) {
			String[] data=line.split(",");
			if (data[0].equals("P")) {
				int id = Integer.parseInt(data[1]);
				String name = data[2];
				double salary = Double.parseDouble(data[3]);
				PermanentEmployee pe = new PermanentEmployee(id, name, salary);
				arr.add(pe);

	        }

	        else if (data[0].equals("C")) {
	        	int id = Integer.parseInt(data[1]);
				String name = data[2];
	            double hour_rate=Double.parseDouble(data[3]);
	            int total_hour=Integer.parseInt(data[4]);
	            ContractEmployee ce = new ContractEmployee(id, name, hour_rate,total_hour);
				arr.add(ce);
	            
	        }
	    }

	    br.close();
	
	
		}
		
	
}
