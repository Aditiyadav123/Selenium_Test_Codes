package org.example;
//Create a Circle class with an instance variable radius (double).
//
//Write a parameterized constructor that takes a double radius as an argument.
//
//Inside this constructor, use the this keyword to distinguish between the local variable radius (the parameter) and the instance variable radius.
//
//Add a method getArea() that returns the area of the circle (
//
//π∗radius
//2
//
//).
//
//In a main method, create a Circle object and print its radius and area.
public class Circle {
    double radius;
    Circle(double cirradius){
        this.radius=cirradius;

    }
    double Area;
    public double getArea(){
        return (3.14*radius)/2;

    }
}
