public class Circle {
int radius;
final double PI = 3.1416;
Circle() {
radius = 1;
}
Circle(int r) {
radius = r;
}
double area() {
return PI * radius * radius;
}
double circumference() {
return 2 * PI * radius;
}
void display() {
System.out.println("Circle:");
System.out.println("Radius: " + radius);
System.out.printf("Area = %.2f%n", area());
System.out.printf("Circumference = %.2f%n", circumference());
}
}