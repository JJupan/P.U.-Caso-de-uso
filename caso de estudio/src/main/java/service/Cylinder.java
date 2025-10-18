package service;

public class Cylinder extends Circle {
    protected double height;

    public Cylinder(double h, double r, double a, double b) {
        super(r, a, b);
        setHeight(h);
    }

    public Cylinder() {
        this(0, 0, 0, 0);
    }

    public void setHeight(double h) {
        height = (h >= 0.0) ? h : 0.0;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return 2 * 3.14159 * radius * (radius + height);
    }

    @Override
    public double volume() {
        return super.area() * height;
    }

    @Override
    public String getName() {
        return "cilindro";
    }

    @Override
    public String toString() {
        return "Círculo = {" + super.toString() + "}; Altura = " + height;
    }
}
