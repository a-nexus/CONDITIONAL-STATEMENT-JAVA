// import java.util.*;
// public class Ifelse{
//     public static void main(String[] args){
//         System.out.print("ENTER YOUR AGE:");
//         Scanner sc = new Scanner(System.in);
//         int age=sc.nextInt();
//         if(age>=18){
//             System.out.println("YES YOU ARE ELIGIBLE");
//         }else{
//             System.out.println("NO YOU ARE NOT");
//         }

//     }
// }

//example 2 checking even or odd

// import java.util.*;
// public class Ifelse{
//     public static void main(String[] args){
//         System.out.print("ENTER THE NUMBER:");
//         Scanner sc=new Scanner (System.in);
//         int num=sc.nextInt();
//         if(num%2==0){
//             System.out.println("NUMBER IS EVEN");

//         }else {
//             System.out.println("NUMBER IS ODD");
//         }
//     }
// }

//ONE MORE EXAMPLE OF CHECKING BETWEEN 2 NUMBER IS GREATER SMALLER AND EQUAL ALSO USES ELSE IF

// import java.util.*;
// public class Ifelse{
//     public static void main(String[] args){
//         System.out.print("ENTER YOUR TWO NUMBER:");
//         Scanner sc=new Scanner (System.in);
//         int a=sc.nextInt();
//         System.out.print("\t");
//         int b=sc.nextInt();
//         if(a>b){
//             System.out.println("A is greater then B");
//         }else if(a<b){
//             System.out.println("B is greater then A");
//         }else{
//             System.out.println("both are equal");
//         }
//     }
// }

//ONE MORE THING IF WE USE IF STATEMENT WITHOUT CURLY BRECES THEN ITS RUN BUT ONE STATEMENT WILL RUN IF THERE IS MANY STATEMENT THEN WE HAVE TO USE CURLY BRACES

// TRY THIS ALSO USING IF STATEMENT WITHOUT CURLY BRACES

import java.util.*;
public class Ifelse{
    public static void main(String[] args){
        System.out.println("ENTER YOUR NUMBER ");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num==1)
            System.out.println("bonjour");
        else{
            System.out.println("nothing");
        }
    }
}
// SO IT IS RUNNING