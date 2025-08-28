package lesson.LMS;

public class Parallelepiped {
    private double length;
    private double width;
    private double height;

    public Parallelepiped(){}

    public Parallelepiped(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length <= 0){
            throw new IllegalArgumentException("БЕРИЛГЕН МААЛЫМАТ ТЕРС САН БОЛБОШ КЕРЕК!");
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width <= 0){
            throw new IllegalArgumentException("БЕРИЛГЕН МААЛЫМАТ ТЕРС САН БОЛБОШ КЕРЕК!");
        }
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0){
            throw new IllegalArgumentException("БЕРИЛГЕН МААЛЫМАТ ТЕРС САН БОЛБОШ КЕРЕК!!");
        }
        this.height = height;
    }

    public double getArea(){
        return 2 * ((height * length) + (length * width) + (height * width));
    }

    public double getVolume(){
        return length * width * height;
    }
}
