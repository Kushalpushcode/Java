import java.util.Scanner;

public class display{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        System.out.println("Enter Your Name:");
        String name = s.nextLine();

        System.out.println("Enter Your College Name:");
        String clg = s.nextLine();

        System.out.println("Enter Your Branch:");
        String branch = s.nextLine();
       
        System.out.println("Name:"+name);
        System.out.println("Branch:"+branch);
        System.out.println("College:"+clg);


    }
}