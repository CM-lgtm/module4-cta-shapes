public class Cylinder extends Shape {
    private double radius;
    private double height;
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    public double surface_area() {
        return 2.0 * Math.PI * radius * (height + radius);
    }
    public double volume() {
        return Math.PI * radius * radius * height;
    }
    public String toString() {
        return String.format("Cylinder r=%.0f h=%.0f, surface area=%.2f, volume=%.2f", radius, height, surface_area(), volume());
    }
}