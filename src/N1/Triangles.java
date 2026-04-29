package N1;

public class Triangles {
    private int sideA;
    private int sideB;
    private int sideC;
    public Triangles(int sideA, int sideB, int sideC){
        this.sideA = Math.abs(sideA);
        this.sideB = Math.abs(sideB);
        this.sideC = Math.abs(sideC);
    }
    public int getArea(){
        int p = (sideA + sideB + sideC) / 2;
        return (int) Math.sqrt((p * (p - sideA) * (p - sideB) * (p - sideC)));
    }
    public int getPerimeter(){
        return sideA + sideB + sideC;
    }
    public boolean isEquals(Triangles check) {
        return (getArea() == check.getArea() && getPerimeter() == check.getPerimeter());
    }
}