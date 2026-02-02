// import java.util.*;
// public class Switch{
//     public static void main(String[] args){
//         System.out.println("1=HELLO,2=NAMESTE,3=BONJOUR");
//         System.out.print("ENTER YOUR NUMBER:");
//         Scanner sc=new Scanner (System.in);
//         int num=sc.nextInt();
//         switch(num){
//             case 1 : System.out.println("HELLO");
//             break;
//             case 2: System.out.println("Namaste");
//             break;
//             case 3: System.out.println("bonjour");
//             break;
//             default : System.out.println("Invalid");
//             break;
//         }
//     }
// }

//Make a Calculator. Take 2 numbers (a & b) from the user and an operation as follows : 

// import java.util.*;
// public class Switch{
//     public static void main(String[] args){
        
//         System.out.print("ENTER YOUR FIRST NUMBER:");
//         Scanner sc=new Scanner (System.in);
//         int a=sc.nextInt();
//         System.out.print("Enter your second number:");
//         int b=sc.nextInt();
//         System.out.println("enter the Arithmetic sign you want to do ");
//         char calculator=sc.next().charAt(0);
//         switch(calculator){
//             case '+':System.out.println(a+b);
//             break;
//             case '-':System.out.println(a-b);
//             break;
//             case '*':System.out.println(a*b);
//             break;
//             case '/':System.out.println(a/b);
//             break;
//             case '%':System.out.println(a%b);
//             break;
//             default :System.out.println("Invalid Option");
//         }
//     }
// }

//SO CALCULATOR IS A EXAMPLE OF SWITCH CASE

//Ask the user to enter the number of the month & print the name of the month. For eg - For ‘1’ print ‘January’, ‘2’ print ‘February’ & so on.

import java.util.*;
public class Switch{
    public static void main(String [] args){
        System.out.print("ENTER THE MONTH NUMBER:");
        Scanner sc=new Scanner (System.in);
        int month=sc.nextInt();
        switch(month){
            case 1: System.out.println("JANUARY");
            break;
            case 2:System.out.println("FEBRUARY");
            break;
            case 3:System.out.println("MARCH");
            break;
            case 4:System.out.println("APRIL");
            break;
              case 5:System.out.println("MAY");
            break;
              case 6:System.out.println("JUNE");
            break;
              case 7:System.out.println("JULY");
            break;
              case 8:System.out.println("AUGUST");
            break;
              case 9:System.out.println("SEPTEMBER");
            break;
              case 10:System.out.println("OCTOBER");
            break;
              case 11:System.out.println("NOVEMBER");
            break;
              case 12:System.out.println("DECEMBER");
            break;
            default : System.out.println("Invalid Month");

        }
    }
}
