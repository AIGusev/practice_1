public class MathOperations {
    public static void main(String[] args) {

        int add1 = add(2, 2);
        int sub1 = subtract(10, 2);
        int ply1 = multiply(5, 5);
        double div1 = divide(12.12, 6.0);
        int fin1 = findMax(10, 11);
        int dif1 = difference(1, 10);
        int are1 = squareArea(10);
        int per1 = squarePerimeter(10);
        double sec1 = convertSecondsToMinutes(100.00);
        double ave1 = averageSpeed(100, 10);
        double hyp1 = findHypotenuse(2, 4);
        double cir1 = circleCircumference(10);
        double ptc1 = calculatePercentage(0.00, 10.0);
        double cel1 = celsiusToFahrenheit(20);
        double fah1 = fahrenheitToCelsius(70);


        System.out.println("add1: " + add1);
        System.out.println("sub1: " + sub1);
        System.out.println("ply1: " + ply1);
        System.out.println("div1: " + div1);
        System.out.println("fin1: " + fin1);
        System.out.println("dif1: " + dif1);
        System.out.println("are1: " + are1);
        System.out.println("per1: " + per1);
        System.out.println("sec1: " + sec1);
        System.out.println("ave1: " + ave1);
        System.out.println("hyp1: " + hyp1);
        System.out.println("cir1: " + cir1);
        System.out.println("prc1: " + ptc1);
        System.out.println("cel1: " + cel1);
        System.out.println("fah1: " + fah1);


    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static int subtract(int x, int y) {
        return x - y;
    }

    public static int multiply(int x, int y) {
        return x * y;
    }

    public static double divide(double x, double y) {
        return x / y;
    }

    public static int findMax(int x, int y) {
        return Math.max(x, y);
    }

    public static int difference(int x, int y) {
        return Math.abs(x - y);
    }

    public static int squareArea(int side) {
        return side * side;
    }

    public static int squarePerimeter(int side) {
        return 4 * side;
    }

    public static double convertSecondsToMinutes(double seconds) {
        return seconds / 60;
    }

    public static double averageSpeed(double distance, double time) {
        return distance / time;
    }

    public static double findHypotenuse(double a, double b) {
        return (Math.sqrt(a * a + b * b));
    }

    public static double circleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    public static double calculatePercentage(double total, double part) {
        if (total == 0) {
            System.out.println("Делить на ноль нельзя");
            return total;
        }
        return (part / total) * 100;
    }


    public static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

}