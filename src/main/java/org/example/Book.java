package org.example;

//Create a Book class with instance variables title (String), author (String), and pages (int).
//
//Write one constructor that accepts only the title and author. Inside this constructor, set pages to 0 by default.
//
//Write a second constructor that accepts title, author, and pages.
//
//In a main method, create a Book object using each of the two constructors and print their details to show that the correct constructor was called.
public class Book {
    String title;
    String author;
    int pages;

    Book(String bookTitle,String authorName,Dog dog) {
        title=bookTitle;
        author=authorName;
        pages=0;
        dog.dogDetails();
        displayName();
    }
   /* Book(String booktitle,String bookauthor,int bookpages) {
        this.title=booktitle;

        this.author=bookauthor;
        this.pages=bookpages;
    }*/

    public void displayName(){
        System.out.println("-----------------------New Object Creation----------------------");
        System.out.println("Book name:"+this.title);
        System.out.println("Author name:"+this.author);
    }

}
