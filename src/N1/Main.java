package N1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Triangles triangles = new Triangles(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
        Triangles triangles1 = new Triangles(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());

        System.out.println("Area = " + triangles.getArea());
        System.out.println("Perimeter = " + triangles.getPerimeter());
        System.out.println("Area = " + triangles1.getArea());
        System.out.println("Perimeter = " + triangles1.getPerimeter());

        if (triangles.isEquals(triangles1)){
            System.out.println("Triangles is equals");
        }
        else {
            System.out.println("Triangles is not equals");
        }
    }
}