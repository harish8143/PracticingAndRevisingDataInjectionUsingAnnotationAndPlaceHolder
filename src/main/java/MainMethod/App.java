package MainMethod;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sun.tools.javac.api.DiagnosticFormatter.Configuration;

import ApplicationEntities.CompanyDetails;
import ApplicationEntities.EmployeeDetails;

public class App {
	public static void main (String[]args) {
		ApplicationContext context =new AnnotationConfigApplicationContext(ConfigurationFile.class);
		System.out.println("Configuration has beeen Created Sucessfulyyy");
		
		CompanyDetails cd=context.getBean("company",CompanyDetails.class);
		System.out.println(cd);
		System.out.println("This is the Details of the Company");
		
		EmployeeDetails ed =context.getBean("employee",EmployeeDetails.class);
		System.out.println(ed);
		System.out.println("This is the Details of the EmployeeDetails");
	}

}
