package N2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            GrapeTree grapeTree = new GrapeTree(scanner.next(), scanner.nextInt());
            System.out.println(grapeTree.getInfo());
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a numeric value!");
        }
    }
}