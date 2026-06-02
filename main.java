import java.util.Scanner;

class main{
    public static void main(String[] args){
        // System.out.println("Hello World");
        // System.out.println("JAVA!!");
        // int a = 12;
        // System.out.println(a);
        // boolean c = true;
        // System.out.println(c);
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter your first name");
        String fname = scanner.nextLine();
        System.out.println("firstname:"+fname);

        System.out.println("enter your last name");
        String lname = scanner.nextLine();
        System.out.println("lastname:"+lname);

        System.out.println("enter your age");
        int age = scanner.nextInt();
        System.out.println("age:"+age);
         if(age>=18){
            System.out.println("you are eligible to vote");
         } else{
            System.out.println("you are not eligible to vote");
         }
         System.out.println("enter a number:");
         int num = scanner.nextInt();
         for(int i=1; i<=10; i++){
            System.out.println(num+" x "+i+" = "+(num*i));
         }

    }
}



