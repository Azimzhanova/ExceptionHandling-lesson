package lesson.LMS;

public class Cylinder {
    private double radius;
    private double height;

    public Cylinder(){}

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0){
            throw new IllegalArgumentException("БЕРИЛГЕН МААЛЫМАТ ТЕРС САН БОЛБОШ КЕРЕК!");
        }
        this.radius = radius;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0){
            throw new IllegalArgumentException("БЕРИЛГЕН МААЛЫМАТ ТЕРС САН БОЛБОШ КЕРЕК!");
        }
        this.height = height;
    }

    public double getArea(){
        return 2 * Math.PI * radius * (height + radius);
    }

    public double getVolume(){
        return Math.PI * radius * radius * height;
    }
}
