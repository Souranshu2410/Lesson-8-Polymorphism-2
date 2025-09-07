//this program is created to teach the concept of abstraction
abstract class Objects{
    //Abstract method declaration
    abstract void showShape();
    public void shape(){
        System.out.println("I'm form abstract class");
    }
}

class Sphere extends Objects{
    /**This is indirectly an overridden showshape method by making use of abstract class */
    void showShape() {
        System.out.println("Object type is a Sphere");
    }
}

class Cuboid extends Objects{
    /* This is indirectly an overridden showshape method by making use of abstract class */
    void showShape() {
        System.out.println("Object type is Cuboid.");
    }
}

class Prism extends Objects{
    /* This is indirectly an overridden showshape method by making use of abstract class */
    void showShape() {
        System.out.println("Object type is Prism");
    }
}

public class Main {
    public static void main(String args[]){
        Objects obj = new Sphere();//Object of sphere
        obj.showShape();
        obj = new Cuboid();//cuboid
        obj.showShape();
        obj = new Prism();//prism
        obj.showShape();
        obj.shape();
    }
}