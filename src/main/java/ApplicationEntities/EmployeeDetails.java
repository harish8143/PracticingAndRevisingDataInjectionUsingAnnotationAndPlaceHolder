package ApplicationEntities;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("employee")
public class EmployeeDetails {
	private String empName;
	private String empAddress;
	private long empPhoneNo;
	
	public EmployeeDetails() {
		System.out.println("This is the Empty Constructor in Employee Class");
	}

	public EmployeeDetails(String empName, String empAddress, long empPhoneNo) {
		super();
		this.empName = empName;
		this.empAddress = empAddress;
		this.empPhoneNo = empPhoneNo;
		System.out.println("This is the Constructor on emp Class");
	}

	public String getEmpName() {
		return empName;
	}

	@Value("${employee.empName}")
	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpAddress() {
		return empAddress;
	}

	@Value("${employee.empAddress}")
	public void setEmpAddress(String empAddress) {
		this.empAddress = empAddress;
	}

	public long getEmpPhoneNo() {
		return empPhoneNo;
	}

	@Value("${employee.empPhoneNo}")
	public void setEmpPhoneNo(long empPhoneNo) {
		this.empPhoneNo = empPhoneNo;
	}

	@Override
	public String toString() {
		return "EmployeeDetails [empName=" + empName + ", empAddress=" + empAddress + ", empPhoneNo=" + empPhoneNo
				+ "]";
	}
	
	

}
