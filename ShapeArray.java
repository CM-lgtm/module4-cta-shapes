import java.util.Scanner;

public class ShapeArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Choose example 1, 2, or 3:");
        System.out.println("1) Sphere r=4,  Cylinder r=3 h=6,   Cone r=2 h=5");
        System.out.println("2) Sphere r=7,  Cylinder r=5 h=10,  Cone r=3 h=9");
        System.out.println("3) Sphere r=12, Cylinder r=8 h=14,  Cone r=6 h=11");
        System.out.print("Choice: ");
        String choice = in.nextLine().trim();

        if (choice.equals("1")) {
            runSet(4, 3, 6, 2, 5);
        } else if (choice.equals("2")) {
            runSet(7, 5, 10, 3, 9);
        } else if (choice.equals("3")) {
            runSet(12, 8, 14, 6, 11);
        } else {
            System.out.println("Invalid choice");
        }
    }

    private static void runSet(int sphereR, int cylR, int cylH, int coneR, int coneH) {
        Shape s1 = new Sphere(sphereR);
        Shape s2 = new Cylinder(cylR, cylH);
        Shape s3 = new Cone(coneR, coneH);
        Shape[] shapeArray = new Shape[] { s1, s2, s3 };
        for (Shape s : shapeArray) {
            System.out.println(s.toString());
        }
    }
}