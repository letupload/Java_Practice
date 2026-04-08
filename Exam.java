

public class Exam {
//     
  public static void exam(boolean Attendance) {
    try{
        if(Attendance==false){
            throw new Exception("You are not allowed to take the exam");
        }
        else{
            System.out.println("You are allowed to take the exam");
        }
    }
    catch(Exception e){
        e.printStackTrace();
}
    }
        public static void main(String[] args) {
            exam(false);
            exam(true);
        }
    }
