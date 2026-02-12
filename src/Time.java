import java.util.Scanner;

class InvalidHourException extends Exception {
    InvalidHourException(String msg) { super(msg); }
}

class InvalidMinuteException extends Exception {
    InvalidMinuteException(String msg) { super(msg); }
}

class InvalidSecondException extends Exception {
    InvalidSecondException(String msg) { super(msg); }
}

class Time {
    int h, m, s;

    void getTime() throws InvalidHourException, InvalidMinuteException, InvalidSecondException {

        if (h < 0 || h > 24)
            throw new InvalidHourException("hour is not greater than 24");

        if (m < 0 || m > 60)
            throw new InvalidMinuteException("hour is not greater than 60");

        if (s < 0 || s > 60)
            throw new InvalidSecondException("hour is not greater than 60");

        System.out.println("Correct Time-> " + h + ":" + m + ":" + s);
    }
}

class TimeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t = new Time();
        try {
            System.out.print("Enter hours: ");
            t.h = sc.nextInt();

            System.out.print("Enter minutes: ");
            t.m = sc.nextInt();

            System.out.print("Enter seconds: ");
            t.s = sc.nextInt();

            t.getTime();
        }
        catch (Exception e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}
