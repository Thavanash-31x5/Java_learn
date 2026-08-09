package javalearn;
public class Main {

    void meth(){
        System.out.println("this function is from the class main");
    }
    public static void main() {
        Main obj= new Main();
        obj.meth();


    }
}