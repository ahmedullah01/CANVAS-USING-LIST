public class Pen {
    line line;
    Display_triangle t1 = new Display_triangle();
    point position;
    Pen(){
        position = new point(0,0);
    }
    Pen(point other){
        position = new point(other.x , other.y);
    }
    public void moveTo(point other){
        System.out.println(position + " to" + other);
        this.position = other;
    }
    public void lineTo(point other){
        System.out.println(position +"to" +  other);
        point startcopy = this.position;
        point endcopy = other;
        t1.add(startcopy,endcopy);

    }
}
