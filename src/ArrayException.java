import java.util.Scanner;

class ArrayException {
    public static void main(String[] args) {
        int a[] = new int[4];   // array size = 4
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        try {
            for (int i = 0; i < 5; i++) {
                a[i] = sc.nextInt();   // error at i = 4
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        }
    }
}
