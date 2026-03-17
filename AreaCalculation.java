public class AreaCalculator{
    public static void main(String[] args){
    int area;
    // int perimeter = 0;
    // double Triangle = 0;

    Rectangle r1 = new Rectangle(6);
    // r1.width(5);
    // IO.println("Width : "+r1.getWidth());
    // r1.heigh(4);
    area = r1.calculateArea();
    // area = width * heigh;
    // area = calculateArea(width,heigh);
    IO.println("Rectangle Area : "+area);

    // perimeter = calculatePerimeter(width,heigh);
    // IO.println("Perimeter : "+perimeter);

    // Triangle = calculateleHeigh(base,rectangleHeigh);
    // IO.println("Triangle : "+Triangle);
    }
}