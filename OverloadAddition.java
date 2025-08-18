public class OverloadAddition {
    // method without parameters
    public void add() {
        int a = 30;
        int b = 28;
        int c = a + b; // declare c
        System.out.println("Addition1 is: " + c);
    }

    // method with int parameters
    public int add(int a, int b) {
        int c = a + b;
        return c;
    }

    // method with double parameters
    public double add(double a, double b) {
        double c = a + b; // should be double
        return c;
    }

    // method with float parameters
    public float add(float a, float b) {
        float c = a + b;
        return c;
    }

    public static void main(String args[]) {
        OverloadAddition o = new OverloadAddition();

        o.add(); // no parameter version

        System.out.println("Addition2 is: " + o.add(2, 4));   // int version
        System.out.println("Addition3 is: " + o.add(2.5, 4.5)); // double version
        System.out.println("Addition4 is: " + o.add(2f, 4f)); // float version
    }
}
