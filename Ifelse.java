import java.util.*;
public class Ifelse{
    public static void main(String[] args){
        System.out.print("ENTER YOUR AGE:");
        Scanner sc = new Scanner(System.in);
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("YES YOU ARE ELIGIBLE");
        }else{
            System.out.println("NO YOU ARE NOT");
        }

    }
}