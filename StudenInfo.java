public class StudenInfo{

    String name;
    int age;
    String course;

    void displayInfo(){
       
        
        System.out.println("course:"+course);


        }
        public static void main(String[]args){
            StudenInfo student1 = new StudenInfo();

            student1.name = "maribel";
            student1.age = 46;
            student1.course = "bsit";
            
            student1.displayInfo();



        }

        }
        