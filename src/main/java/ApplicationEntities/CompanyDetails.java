package ApplicationEntities;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("company")
public class CompanyDetails {
	private String companyName;
	private String companyAddress;
	private double companyTurnOver;
	
	@Autowired
	public EmployeeDetails empDetails;
	
	public CompanyDetails() {
		System.out.println("This is an Empty Constructor in Company Class...");
	}

	public CompanyDetails(String companyName, String companyAddress, double companyTurnOver,
			EmployeeDetails empDetails) {
		super();
		this.companyName = companyName;
		this.companyAddress = companyAddress;
		this.companyTurnOver = companyTurnOver;
		this.empDetails = empDetails;
		System.out.println("This is an Parameterized Constructor in CompanyDetails...");
	}

	public String getCompanyName() {
		return companyName;
	}

	@Value("${company.companyName}")
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	@Value("${company.companyAddress}")
	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public double getCompanyTurnOver() {
		return companyTurnOver;
	}

	@Value("${company.companyTurnOver}")
	public void setCompanyTurnOver(double companyTurnOver) {
		this.companyTurnOver = companyTurnOver;
	}

	public EmployeeDetails getEmpDetails() {
		return empDetails;
	}

	public void setEmpDetails(EmployeeDetails empDetails) {
		this.empDetails = empDetails;
	}

	@Override
	public String toString() {
		return "CompanyDetails [companyName=" + companyName + ", companyAddress=" + companyAddress
				+ ", companyTurnOver=" + companyTurnOver + ", empDetails=" + empDetails + "]";
	}
	
	

}
