
import java.util.Date;
import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date.toString());
        System.out.println("Hello, World!");            
        Addition addition = new Addition();
        ArrayPrint arrayPrint = new ArrayPrint();
        arrayPrint.printArray();
        Multiplication multiplication = new Multiplication();
        multiplication.multiply();
  Subtraction subtraction = new Subtraction();
try (Scanner scanner = new Scanner(System.in)) {
     System.out.println("entwer your name");
            String name= scanner.nextLine();
            System.out.println("enter a");
            int c = scanner.nextInt();
            System.out.println("you enter b");
            int d = scanner.nextInt();
            System.out.println("Hello, " + name + "!");
             addition.add(c,d);
             multiplication.multiply();
             subtraction.subtract(c,d);

             
    
}
}
}

class Addition {
    public void add(int c, int d) {
        int sum = c + d;
        String goal = "backend engineering";
        System.out.println("Sum: " + sum + " goal: " + goal);
   
         }
          }


class ArrayPrint {
    public void printArray() {
        int[] arr = {1, 3, 4, 5, 6, 7, 8, 9, 10};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}

class Multiplication {
    public void multiply() {
        int c = 5;
        int d = 10;
        double product = (double) (c * d);
        System.out.println("Product: " + product);
    }
}
class Subtraction {
    public  void subtract( int a,int b) {
        int difference =a-b;
        System.out.println("Difference: " + difference);
    }
      }
by haftom gebrehiwet
      
