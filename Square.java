public class Square extends Rectangle{

    public Square(){}

    public Square(double side){
        super();
        setSide(side);
    }

    public Square(String color, boolean filled, double side){
        super(color,filled,side,0);
        setSide(side);
    }

    public double getSide(){
        return getWidth();
    }

    public void setSide(double side){
        setWidth(side);
    }

    @Override
    public double getArea() {
        return getSide()*getSide();
    }

    @Override
    public double getPerimeter() {
        return 4*getSide();
    }

    @Override
    public String toString() {
        return "A Square with side= " + getSide() +
                ", which is a subclass of " + super.getClass() +
                ", which is a subclass of " + (new Shape(this.getColor(),this.isFilled())).toString();
        //Last line for shown the square attributes that he takes from the shape class
    }
}
