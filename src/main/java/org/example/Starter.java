package org.example;

public class Starter {
    public static void main(String[] args) {
      /*  Dog dg = new Dog();
        dg.dogDetails();
        Dog dg1=new Dog(30,"Tommy");
        System.out.println("Dog Details"+dg1.name+dg1.age);
        Circle cir= new Circle(24);
        System.out.println("Radius of the circle = "+cir.radius);
        cir.getArea();
        System.out.println("Area of the cicle = "+cir.getArea());*/
        Book Bk=new Book("Aditi","Aditi Yadav",new Dog(5,"Tommy"));

//        Bk.displayName(new Book("Avinash","Avinash Kumar"));
//        System.out.println(Bk.title+" "+Bk.author+" "+Bk.pages);
//        Book bk1= new Book("Aashish","Aashish Kuma");
//        System.out.println(bk1.title+bk1.author+bk1.pages);
        HandleEncap_Method hd=new HandleEncap_Method();
        hd.setX(100);
        int num=hd.getX();
        System.out.println(num);
    }
}
