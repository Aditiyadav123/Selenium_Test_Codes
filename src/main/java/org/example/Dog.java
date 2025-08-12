package org.example;

//Create a Dog class that has two instance variables: name (String) and age (int).
//
//Write a default constructor that initializes name to "Unknown" and age to 0.
//
//Write a parameterized constructor that takes a String name and an int age as arguments and initializes the instance variables with these values.
//
//In a main method, create one Dog object using the default constructor and another using the parameterized constructor.
//
//Print the details of both dogs.
public class Dog {
    String name;
    int age;

    public Dog(int youngage, String nickname) {
        this.age = youngage;
        this.name = nickname;

    }

    public Dog() {
        this.name = "Unknown";
        this.age = 30;
    }

    void dogDetails() {
        System.out.println("The name of  dog and age= " + name + " " + age);
    }
}
