package model;

public class Square implements Shape {
    private final Double side;

    public Square(Double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side length must be greater than zero");
        }
        this.side = side;
    }

    public Double getSide() {
        return side;
    }

    @Override
    public Double getArea() {
        return side * side;
    }
}