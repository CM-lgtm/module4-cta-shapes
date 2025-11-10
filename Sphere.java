public class Sphere extends Shape {
    private double radius;
    public Sphere(double radius) {
        this.radius = radius;
    }
    public double surface_area() {
        return 4.0 * Math.PI * radius * radius;
    }
    public double volume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
    public String toString() {
        return String.format("Sphere r=%.0f, surface area=%.2f, volume=%.2f", radius, surface_area(), volume());
    }
}