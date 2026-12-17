package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double res = 0;
        for (int i = 0; i < points.size(); i++) {
            Point point = points.get(i);
            res += point.distance(points.get((i + 1) % points.size()));
        }
        return res;
    }

    // getAverageSide()
    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            Point point = points.get(i);
            if (max < point.distance(points.get((i + 1) % points.size()))) {
                max = point.distance(points.get((i + 1) % points.size()));
            }
        }
        return max;
    } 
}
