package models;

public class Point {
    private double x;
    private double y;
    
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // distance(Point dest) - distance from current point to the dest point
    // constructor having both parameters
    public double distance(Point dest) {
        double part1 = Math.abs(dest.x - x);
        double part2 = Math.abs(dest.y - y);
        return Math.sqrt(part1 * part1 + part2 * part2);
    }

    // toString
    public String toString() {
        return "x = " + x + ", y = " + y + ", distance is " + distance(this);
    }
}
