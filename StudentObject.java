public class StudentObject {//Code is the same other than a few variables I changed to fit my code.
   private String FirstName;
   private String SurName;
   private int Age;

    StudentObject (String FirstName, String SurName, int Age){
        this.FirstName=FirstName;
        this.SurName=SurName;
        this.Age=Age;
    }
    public String toString(){
        return FirstName+" "+SurName+" age "+Age;
    }
    public String getFirstName(){
        return FirstName;
    }
    public String getSurName(){
        return SurName;
    }
    public int getAge(){
        return Age;
    }
    public void changeFirstName(String newFirstName){
        FirstName=newFirstName;
    }
    public void changeSurName(String newSurName){
        SurName=newSurName;
    }
    public void changeAge(int newAge){
        Age=newAge;
    }
}