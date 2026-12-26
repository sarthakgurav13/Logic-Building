import java.util.Scanner;

class program24
{
    public static void main ( String A[])
    {
    Scanner scanner = null;     
    String sName = null;        

    scanner = new Scanner(System.in);

    System.out.println("Enter your name :");
    
    sName = scanner.next();         //next() is used to take input of single word 
                                    // nextLine() is used to take input of multiple words.
    System.out.println("Wellcome " +sName  );
    }
}