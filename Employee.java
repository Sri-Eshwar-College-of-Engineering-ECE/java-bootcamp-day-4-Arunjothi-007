
public class Employee {
	 String employeeName;
	    static int count = 0;
	    Employee(String employeeName) {
	        this.employeeName = employeeName;
	        count++;
	    }
	    void display() {
	        System.out.println("Employee Name: " + employeeName);
	    }
	    public static void main(String[] args) {
	        Employee e1 = new Employee("Raj");
	        Employee e2 = new Employee("Kumar");
	        Employee e3 = new Employee("Ravi");

	        e1.display();
	        e2.display();
	        e3.display();

	        System.out.println("Total Employees: " + count);
	    }
}