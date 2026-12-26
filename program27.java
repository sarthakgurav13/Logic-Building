import java.util.Scanner;

class program27
{
    public static void main ( String A[])
    {
    Scanner scanner = null;     
    String sName = null; 
    int iAge = 0;
    float fMarks = 0.0;     //Error possible lossy conversion from double to float


    scanner = new Scanner(System.in);

    System.out.println("Enter your name :");
    sName = scanner.next();         //next() is used to take input of single word 
                                    // nextLine() is used to take input of multiple words.
    System.out.println("Enter your age :");
    iAge = scanner.nextInt();

    System.out.println("Enter your Marks");
    fMarks = scanner.nextFloat();

    System.out.println("Wellcome " +sName  );
    System.out.println("your age is : " +iAge);
    System.out.println("Your Marks : " +fMarks);
    }
}