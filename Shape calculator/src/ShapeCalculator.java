import java.util.Scanner;

public class ShapeCalculator {

    public static void showMenu() {
        System.out.println("1 is rectangle");
        System.out.println("2 is triangle");
        System.out.println("3 is circle");
        System.out.println("4 is end code");
    }

    public static int getPositiveInt(Scanner input) {
        int value;
        do { while (!input.hasNextInt()) {
            input.next();
            }
            value = input.nextInt();
        } while (value <= 0);
        return value;
    }

    public static void rectangleArea(double length, double width) {
        System.out.println(length * width);
    }

    public static void rectanglePerimeter(double length, double width) {
        System.out.println(2 * length + 2 * width);
    }

    public static void triangleArea(double base, double height) {
        System.out.println(0.5 * base * height);
    }

    public static void trianglePerimeter(double a, double b, double c) {
        System.out.println(a+b+c);
    }

    public static void circleArea(double radius) {
        System.out.println(Math.PI * radius * radius);
    }

    public static void circleCircumference(double radius) {
        System.out.println(2 * Math.PI * radius);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option = 0;

        while (option != 4) {
            showMenu();
            option = getPositiveInt(input);

            if (option == 1) {
       System.out.println("chioces are 1 is Area, 2 is Peremiter");
         int number1 = getPositiveInt(input);
        System.out.print("Enter the lengfh: ");
         double length = input.nextDouble();
         System.out.print("Enter the Witdh: ");
        double width = input.nextDouble();
         if (number1 == 1) {
            rectangleArea
                   (length, width);
      } else if (number1 == 2) {
           rectanglePerimeter(length, width);
       } else {
          System.out.println("You must choose 1 or 2");
      }
     }

            if (option == 2) {
       System.out.println("1 is Area, 2 is Perimeter");
      int number2 = getPositiveInt(input);
      if (number2 == 1) {
         System.out.print("Enter Base value");
        double base = input.nextDouble();
        System.out.print("Enter hieght value ");
          double height = input.nextDouble();
           triangleArea(base, height);
       } else if (number2 == 2) {
        System.out.print("Side a value");
      double a1 = input.nextDouble();
       System.out.print("Side b value");
        double b1 = input.nextDouble();
            System.out.print("Side c value");
    double c1 = input.nextDouble();
      trianglePerimeter(a1, b1, c1);
                } else {
           System.out.println("Please choose 1 or 2");
                }
    }

            if (option == 3) {
                System.out.println("1 is Area, 2 is Circumference");
         int circle = getPositiveInt(input);
       System.out.print("Enter Radius ");
       double radius = input.nextDouble();
                if (circle == 1) circleArea(radius);
      else circleCircumference(radius);
    }

     if (option == 4) {
      System.out.println("code has ended");
   }
      }
       }
       }