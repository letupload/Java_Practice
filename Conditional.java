    import java.util.Scanner;
   /* public class Conditional{
        public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
              System.out.println("Enter your Username:"); 
              String username = sc.next();
              System.err.println("Enter your Password:");
              String password = sc.next();
              if(username.equals("Yogesh") && password.equals("1234")){
                  System.out.println("Login ");
              } else {
                  System.out.println("Not Login ");
              }
        }
    } */


/*public class Conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 
         Number:");
        int number = sc.nextInt();
        if (number % 2 == 0) {
            System.out.println("It is Even Number");
    }else{
        System.out.print("It is Odd Number");
    }
}
} */
  


/*class Conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of days in required year :");
        int days = sc.nextInt();

        if (days == 365) {
            System.out.println("It is a Normal Year");
        } else if (days >= 366) {
            System.out.println("It is a Leap Year");
        }

        sc.close();
    }
}
 */

/*class Conditional{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Number :");
        int number = sc.nextInt();

        if (number > 0) {
            System.out.println("It is Positive Number");
        } else if (number < 0) {
            System.out.println("It is Negative Number");
        } else if (number == 0) {
            System.out.println("It is Zero");
        }else{
            System.out.println("Invalid Input");
        }

        sc.close();
        
    }
}
    */

/*    class Conditional{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your Number a :");
            int a = sc.nextInt();
 System.out.println("Enter your Number b :");
            int b = sc.nextInt();
 System.out.println("Enter your Number c :");
            int c = sc.nextInt();
 if(a>b&&a>c){
System.out.println("A is biggest Number");
}else if (b>a&&b>c){
System.out.println("B is biggest Number");
}else{
System.out.println("C is biggest Number");
}


       
            
        }
    } */

    /*class Conditional{
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your Marks a :");
            Double Marks = sc.nextDouble();
            if (Marks>80){
    System.out.println("You got A+");
} else if (Marks > 60 && Marks < 80){
 System.out.println("You got B");
}else if (Marks < 60 && Marks > 50 )
{
System.out.println("You got C");
}else {
System.out.println("Failed");
}
        }
    }   */

    // Nested if else
  

/*class Conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Gender :");
        String gender = sc.next();

        System.out.println("Enter your Year Of Experience :");
        int yoe = sc.nextInt();

        System.out.println("Enter your Qualification :");
        String qualification = sc.next();

        if (gender.equalsIgnoreCase("Male")) {

            if (yoe >= 10 && qualification.equalsIgnoreCase("PostGraduate")) {
                System.out.println("Your Salary is 15000");
            }
            else if (yoe >= 10 && qualification.equalsIgnoreCase("Graduate")) {
                System.out.println("Your Salary is 10000");
            }
            else if (yoe < 10 && qualification.equalsIgnoreCase("PostGraduate")) {
                System.out.println("Your Salary is 10000");
            }
            else if (yoe < 10 && qualification.equalsIgnoreCase("Graduate")) {
                System.out.println("Your Salary is 7000");
            }

        } else if (gender.equalsIgnoreCase("Female")) {

            if (yoe >= 10 && qualification.equalsIgnoreCase("PostGraduate")) {
                System.out.println("Your Salary is 12000");
            }
            else if (yoe >= 10 && qualification.equalsIgnoreCase("Graduate")) {
                System.out.println("Your Salary is 9000");
            }
            else if (yoe < 10 && qualification.equalsIgnoreCase("PostGraduate")) {
                System.out.println("Your Salary is 10000");
            }
            else if (yoe < 10 && qualification.equalsIgnoreCase("Graduate")) {
                System.out.println("Your Salary is 6000");
            }

        } 
        sc.close();
    }
} */



import java.util.Scanner;

class Conditional {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("w: Withdraw , d: Deposit , b: Balance Enquiry , e: Exit");

        char choose = sc.next().charAt(0);

        switch (choose) {
            case 'w':
                System.out.println("You have selected Withdraw");
                break;

            case 'd':
                System.out.println("You have selected Deposit");
                break;

            case 'b':
                System.out.println("You have selected Balance Enquiry");
                break;

            case 'e':
                System.out.println("You have selected Exit");
                break;

            default:
                System.out.println("Invalid Input");
        }

        sc.close();
    }
}
 

/*class Conditional {
    public static void main(String[] args) {
     Scanner sc = new Scanner (System.in);
    
     System.out.println("Enter yuor holiday : ");
     String Fest= sc.next();
        switch(Fest){
            case "Diwali":
            System.out.println("1 month");
            break;
            case "Holi":
            System.out.println("2 days");
            break;
            case "Christmas":
            System.out.println("5 days");
            break;
            case "Eid":
            System.out.println("5 days");
            break;
            default:
            System.out.println("Invalid Input");
        }
    }} */