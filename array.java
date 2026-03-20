import java.util.Scanner;
public class array{
    public static void main(String[] args) {
        int java [] = new int [10];
        int Dbms [] = new int [10];
        int Stats [] = new int [10];
        int total[] =new int [10];
       int len1 = java.length;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter three subject marks");
        System.out.println("Enter your java marks subject");
        for(int i=0;i<java.length;i++)
        {
            System.out.println("Java marks : student" +(i+1)+":");
            java [i]=sc.nextInt();
            System.out.println("Dbms marks : student" +(i+1)+":");
            Dbms [i]=sc.nextInt();
            System.out.println("Stats marks : student" +(i+1)+":");
            Stats [i]=sc.nextInt();
            total[i] = java[i] + Dbms[i] +Stats[i];
            System.out.println("----------------------------------");
        }
        System.out.println("priniting the result");
        System.out.println("s.no\t Java \t Dbms \t Stats \t total marks");
        for(int i=0;i<java.length;i++)
        {
            System.out.println(i+1 +"\t" +java[i]+"\t"+Dbms[i]+"\t"+Stats[i] +"\t"+total[i]);
        }
    }

}        
        
        