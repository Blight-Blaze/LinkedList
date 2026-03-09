import java.util.Scanner;

public class LinkedListWrapper {//Code completly changed.
    public static void main(String[] args){
        /*System.out.println("This program uses a student object that is stored in a linked list.  The student object has a name, address and studentID");
        System.out.println("This is to help explain a linked list.  this program will create 4 student objects, and add them to the linked list");
        System.out.println("Your linked list will need more methods than this. You will need to be able to traverse the linked list using the data in the nodes");*///unnecessary code.
        LinkedListTest studentList=new LinkedListTest();
        Scanner input=new Scanner(System.in);
        System.out.println();

        int Number=0;
        int Z=0;
        System.out.println("Please enter the first name, last name and age of each student as prompted.");

        for (int Loop = 0; Loop<1;){//Repeats per data item.
            Number++;
            System.out.println("Please enter student number " + Number + "'s first name:");
            String X=input.nextLine();
            System.out.println("Please enter the student's last name:");
            String Y=input.nextLine();
            System.out.println("Please enter the student's age:");
            for (int Temp = 0; Temp < 1;){//repeats until a valid integer is entered.
                try{
                    Z = Integer.parseInt(input.nextLine());
                    Temp++;
                }
                catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid integer for the student's age.");
                }
            }
            StudentObject student=new StudentObject(X,Y,Z);
            studentList.addNode(student);
            for (int Temp = 0; Temp < 1;){//repeats until a valid input is entered.
                System.out.println("Would you like to add another student? (yes/no)");
                String Continue=input.nextLine();
                if (Continue.equals("no")||Continue.equals("No")||Continue.equals("NO")||Continue.equals("N")||Continue.equals("n")){
                    Loop++;
                    Temp++;
                }
                else if (Continue.equals("yes")||Continue.equals("Yes")||Continue.equals("YES")||Continue.equals("Y")||Continue.equals("y")){
                    Temp++;
                }
                else {
                    System.out.println("Invalid input.");
                }
            }    
        }
        StudentObject student = new StudentObject("temp","temp",0);
//I left this code as it is already what I need.
// gets the student at the head of the list, and then prints out each student until it reaches the tail.
        System.out.println(); 
        student=studentList.getHead();
        System.out.println(student);
        while (studentList.hasNext()){
            student=studentList.getNext();
            System.out.println(student);
        }
// gets the student at the tail of the list, and then prints out each student until it reaches the head.
        System.out.println();
        student=studentList.getTail();
        System.out.println(student);
        while (studentList.hasPrevious()){
            student=studentList.getPrevious();
            System.out.println(student);
        }
    input.close();
    System.out.println();
    }
}