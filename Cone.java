public class Cone extends Shape {
    private double radius;
    private double height;
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }
    public double surface_area() {
        double slant = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + slant);
    }
    public double volume() {
        return (Math.PI * radius * radius * height) / 3.0;
    }
    public String toString() {
        return String.format("Cone r=%.0f h=%.0f, surface area=%.2f, volume=%.2f", radius, height, surface_area(), volume());
    }
}