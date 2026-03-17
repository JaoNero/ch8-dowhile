public class Rectangle  {
    private int width ;
    private int heigh ;

    public Rectangle(){
        this.width = 5;
        this.heigh = 4;

    }
    public Rectangle(int width ){
        this.width = width;
        this.heigh = 4;
    }

    public void setWidth(int width ){
        this.width = width;
    }
    public void getWidth(){
        return this.width;
    }

    public int calculateArea(){
    return this.width*this.heigh;
}
    public int calculatePerimeter(int width, int heigh){
        this.width = width;
        this.heigh = heigh;
    return (2*this.width)+(2*this.heigh);
}
}