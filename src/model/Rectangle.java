package model;

public class Rectangle implements Shape {
    private final Double width;
    private final Double height;

    public Rectangle(Double width, Double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be greater than zero");
        }
        this.width = width;
        this.height = height;
    }

    public Double getWidth() {
        return width;
    }

    public Double getHeight() {
        return height;
    }

    @Override
    public Double getArea() {
        return width * height;
    }
}