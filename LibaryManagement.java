import java.util.ArrayList;
import java.util.Scanner;

class Book
{
    String title;
    String author;
    Boolean issued;
    
    Book(String title, String author)
    {
        this.title = title;
        this.author = author;
        this.issued = false;

    }

    void display()
    {
        System.out.println
        (
            "Book:" + title +
            "|Author:" + author +
            "| Status: " + 
            (issued ? "Issued" : "Available")
        );
        
    }
}

public class LibaryManagement 
{
    public static void main(String [] args ) 
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<Book>books = new ArrayList<>();

        System.out.println(" Enter book name: ");
        String titel = sc.nextLine();

        System.out.println("Enter author name: ");
        String author = sc.nextLine();

        books.add(new Book(titel, author));

        System.out.println("\nLibrary Records: ");

        for(Book b : books) 
        {
            b.display();
        }
        sc.close();
    }
}