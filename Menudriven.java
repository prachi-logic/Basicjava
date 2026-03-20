import java.util.Scanner;
public class Menudriven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float area,l,b,r,side;
        float PI=3.14f;
        int option;
        char ch='y';
        do{
           System.out.println("/t/t Welcome to Menu Driven program for area claculation");
           System.out.println(" 1: Circle area");
           System.out.println("2: Rectangle area");
           System.out.println("3:square area");
           System.out.println("Enter your option:");
           option = sc.nextInt();
           switch (option)
           {
            case 1:
                System.out.println("Enter the radius of circle:");
                r=sc.nextFloat();
                area=PI*r*r;
                System.out.println("area of circle is:"+area);
            break;
            case 2:
                System.out.println("Enter the length of rectrangle:");
                l=sc.nextFloat();
                System.out.println("Enter the breath of a rectrangle");
                b=sc.nextFloat();
                area=l*b;
                System.out.println("area of rectangle is :"+area);
            break;
            case 3:
                System.out.println("Enter side of the square:");
                side=sc.nextFloat();
                area= side*side;
                System.out.println("Area of square is:" +area);
            break;
                default:
                    System.out.println("Invalid input");}
                    System.out.println("Do you wish to continue(y/n)");
                    ch=sc.next().charAt(0);
                }while (ch=='y');
        }
    }
        
               
            
        

        

    

    

