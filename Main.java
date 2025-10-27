//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("==============Shapes part==============");
        Shape[] shapes = new Shape[3];
        shapes[0] = new Shape();
        shapes[0].setFilled(false);
        shapes[1] = new Shape("Red", true);
        shapes[1].setColor("Black");
        shapes[2] = new Shape("Blue", false);
        shapes[2].setFilled(shapes[1].isFilled());
        for(Shape s : shapes){
            System.out.println("⬤ " + s);
        }


        System.out.println("==============Circles part==============");
        Circle[] circles = new Circle[3];
        circles[0] = new Circle();
        circles[1] = new Circle(3);
        circles[2] = new Circle("Brown",true,4);
        circles[0].setRadius(circles[2].getPerimeter());
        for(Circle c : circles){
            System.out.println("⬤ " + c);
            System.out.println("- its area = " + c.getArea());
            System.out.println("- its perimeter = " + c.getPerimeter());
        }


        System.out.println("==============Rectangles part==============");
        Rectangle[] rectangles = new Rectangle[3];
        rectangles[0] = new Rectangle();
        rectangles[1] = new Rectangle(13,10);
        rectangles[2] = new Rectangle("White",false,5,3.5);
        rectangles[1].setColor(circles[1].getColor());
        for(Rectangle r : rectangles){
            System.out.println("⬤ " + r);
            System.out.println("- its area= " + r.getArea());
            System.out.println("- its perimeter= " + r.getPerimeter());
        }


        System.out.println("==============square part==============");
        Square[] squares = new Square[3];
        squares[0] = new Square();
        squares[1] = new Square(4);
        squares[2] = new Square("Yellow",true,7);
        squares[0].setColor("Brown");
        for(Square s : squares){
            System.out.println("⬤ " + s);
            System.out.println("- its area= " + s.getArea());
            System.out.println("- its perimeter= " + s.getPerimeter());
        }
    }
}