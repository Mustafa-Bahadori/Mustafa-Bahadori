public class Main {
    public static void main(String[] args) {
 ICTF ICTF= new ICTF();
ICTF.Location_of_Faculty=" Abdulaq Intersiction";
ICTF.name_of_faculty=" Information Communication Technology";
ICTF.Number_of_Department=2;
ICTF.Name_of_Department=" ISE Department";
ICTF.NUmber_of_Class= 20;

        System.out.println(" Information of my University");
        System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
        System.out.println("Location_of_Faculty is = "+ICTF.Location_of_Faculty+"\n"+"name_of_faculty is = " + ICTF.name_of_faculty+"\n"+
        "Number_of_Department is = "+ICTF.Number_of_Department+"\n"+"Name_of_Department is = "+ICTF.Name_of_Department+"\n"+
                "NUmber_of_Class is = "+ICTF.NUmber_of_Class);
        ICTF.my_university();
        System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
        System.out.println();

        Kateb Kateb_University=new Kateb();
        Kateb_University.Location_of_Faculty=" Darlaman Streat";
        Kateb_University.name_of_faculty=" computer science ";
        Kateb_University.Name_of_Department=" IT ";
        Kateb_University.Number_of_Department=10;
        Kateb_University.NUmber_of_Class=21;
        System.out.println(" Information of a University");
        System.out.println("******************************************************");
        System.out.println("Location_of_Faculty is = "+Kateb_University.Location_of_Faculty+"\n"+"name_of_faculty is = " + Kateb_University.name_of_faculty+"\n"+
                "Number_of_Department is = "+ Kateb_University.NUmber_of_Class+"\n"+"Name_of_Department is = "+Kateb_University.Name_of_Department+"\n"+
                "NUmber_of_Class is = "+Kateb_University.NUmber_of_Class);
        System.out.println("******************************************************");
    }
}
 class University {
    String name_of_faculty;
    String Location_of_Faculty;
}
 class ICTF extends University {
    int  Number_of_Department;
    String Name_of_Department;
    int NUmber_of_Class;

     void my_university() {
         System.out.println(" Currently I'm going in this university");
     }

 }
class Kateb extends University{
    int Number_of_Department;
    String Name_of_Department;
    int NUmber_of_Class;

}
