import java.util.Scanner;
import java.lang.Math;
import java.util.Random;

public class Main {
    // line comment
    /*
    multi lines
    comments
     */
    public static void main() {

//        int count = 10;
//        var n = 123;
//        var flag = true;
//        final int max = 500;

        // bool: true, false
        // int: 102, -234, 0
        // double: 2345.12, 178e-2
        // float: 2345.12f, 178e-2F
        // char: 'A', '\n', '\u0422'
        // string: "Hello"
        // references: null

//        System.out.println("Count = " + count);
//        System.out.printf("Count = %d\n", count);
//
//        boolean f; // true, false // 1 byte
//        byte bt; // -128..127 // 1 byte
//        short sh; // -32768..32767 // 2 bytes
//        int i; // -2147483648..2147483647 // 4 bytes
//        long lg; //  8 bytes
//
//        double x; // 8 bytes
//        float y; // 4 bytes
//
//        char ch; // 2 byte
//
//        System.out.print("Hello");
//        System.out.println("Hello");
//        System.out.printf("Int: %d, Hex: %x, Real: %f, Exp: %e, Char: %c, String: %s, Bool: %b",
//                            123, 123, 123.5, 123.5, 'A', "Hello", false);
//
        Scanner in = new Scanner(System.in);

        int i2 = in.nextInt();
        double xx = in.nextDouble();
        String str = in.nextLine();

//        int a = in.nextInt();
//        int b = in.nextInt();
//        System.out.println(a + " + " + b + " = " + (a + b));
//        System.out.println(a + " - " + b + " = " + (a - b));
//        System.out.println(a + " * " + b + " = " + (a * b));
//        System.out.println(a + " / " + b + " = " + (a / b));
//        System.out.println(a + " % " + b + " = " + (a % b));
//        System.out.println("a++ = " + (a++));
//        System.out.println("++a = " + (++a));
//        System.out.println("b-- = " + (b--));
//        System.out.println("--b = " + (--b));
//
//        System.out.printf("%d & %d = %d\n", a, b, (a & b));
//        System.out.printf("%d | %d = %d\n", a, b, (a | b));
//        System.out.printf("%d ^ %d = %d\n", a, b, (a ^ b));
//        System.out.printf("~%d = %d\n", a, ~a);
//        System.out.printf("%d << 2 = %d\n", a, (a << 2));
//        System.out.printf("%d >> 2 = %d\n", b, (b >> 2));
//
//
//        System.out.printf("%b && %b = %b\n", false, false, (false && false));
//        System.out.printf("%b && %b = %b\n", false, true, (false && true));
//        System.out.printf("%b && %b = %b\n", true, false, (true && false));
//        System.out.printf("%b && %b = %b\n", true, true, (true && true));
//
//        System.out.printf("%b || %b = %b\n", false, false, (false || false));
//        System.out.printf("%b || %b = %b\n", false, true, (false || true));
//        System.out.printf("%b || %b = %b\n", true, false, (true || false));
//        System.out.printf("%b || %b = %b\n", true, true, (true || true));
//
//        System.out.printf("!%b = %b\n", false, !false);
//        System.out.printf("!%b = %b\n", true, !true);

        // <, > <=, >=, ==, !=

//        int vr1 = 10, vr2 = 20;
//        if(vr1 < 100 | ++vr2 >= 20)
//            System.out.println("true block");
//        System.out.println(vr2);

        /*
        +=, -=, *=, /=, %=, &=, |=, ^=, <<=, >>=
         */

        int a = 1000;
        byte b = 100;
        a = b;

        float x = 23.997F;
        a = Math.round(x);

        if (a > 100) {
            // true
        }

        if (a > 100) {
            // true
        } else {
            // false
        }

        if (a > 100) {
            // true
        } else if (a < 100) {
            // false
        } else {

        }

        int c = (a > 100) ? 5 : -5;

        int result;
        switch (a) {
            case 1:
                result = 1;
                break;
            case 2:
                result = 2;
                break;
            default:
                result = 0;
                break;
        }

        switch (a) {
            case 1 -> result = 1;
            case 2 -> result = 2;
            default -> result = 0;
        }

        result = switch (a) {
            case 1 -> 1;
            case 2 -> 2;
            default -> 0;
        };

        int n = 0;
        while(n < 10){
            System.out.println(n);
            n++;
        }

        do{
            System.out.println(n);
            n--;
        }while(n > 0);

        for(int i = 0; i < 10; i++){
            continue;
            //break;
        }

        int size = 10;
        int array[] = new int[size];
        int[] array1 = new int[size * 2];

        array[1] = 123;

        int l = array.length;

        int w = 3;
        int h = 4;
        int[][] matrix = new int[w][h];
        int[][] zmatrix = new int[w][];
        zmatrix[0] = new int[3];
        zmatrix[1] = new int[4];
        zmatrix[2] = new int[5];

        Random random = new Random();
        for(int i = 0; i < array.length; i++)
            array[i] = random.nextInt(0, 99);
        for(var item : array)
            System.out.printf("%d ", item);
        System.out.println();

        for(int i = 0; i < zmatrix.length; i++)
            for(int j = 0; j < zmatrix[i].length; j++)
                zmatrix[i][j] = random.nextInt(1, 99);

        for(var arr : zmatrix){
            for(var item : arr)
                System.out.printf("%3d", item);
            System.out.println();
        }


    }
}
