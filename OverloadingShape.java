public class OverloadingShape {
    public void area() {
        int length = 23;
        int breadth = 12;
        int t = length * breadth;
        System.out.println("The area of rectangle is: " + t);
    }

    public double area(double a, double b) {
        double t = 0.5 * a * b;
        return t;
    }

    public float area(float a) {
        float t = 3.14f * a * a;
        return t;
    }

    public static void main(String args[]) {
        OverloadingShape i = new OverloadingShape();
        i.area();
        System.out.println("The area of triangle is: " + i.area(12, 2));
        System.out.println("The area of circle is: " + i.area(8f));
    }
}
