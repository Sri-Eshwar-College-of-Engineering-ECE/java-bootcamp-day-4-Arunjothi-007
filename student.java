

	public class student {
		  String Name;
		  int rollNo;
		  student(String Name, int rollNo){
			  this.Name = Name;
			  this.rollNo = rollNo;
		  }
		void display() {
			System.out.println("Student Name: " + Name);
			System.out.println("Student rollNo: " + rollNo);
			System.out.println();
			}
		public static void main(String[] args) {
			student s1 = new student("Kumar", 101);
			student s2 = new student("Raj", 102);	
			s1.display();
			s2.display();
		}
		}


