import java.util.ArrayList;

public class LibraryUtility {

    
    public static void displaySystemMessage() {
        System.out.println(" Welcome to Library Management System");
    }

  
    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

   
    public static LibraryBook searchById(ArrayList<LibraryBook> books, int id) {
        for (LibraryBook b : books) {
            if (b.bookId == id) {
                return b;
            }
        }
        return null;
    }

   
    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook b1 = new LibraryBook("Java Basics", 101, "James");
        LibraryBook b2 = new LibraryBook("OOP Guide", 102, "Martin", "Advanced OOP");

        ReferenceBook r1 = new ReferenceBook("Encyclopedia", 201, "Oxford");

        ArrayList<LibraryBook> list = new ArrayList<>();
        list.add(b1);
        list.add(b2);
        list.add(r1);

       
        b1.issueBook("Shivanshu");
        b2.issueBook("Ravi", 10);

        r1.issueBook("Amit");

        b1.returnBook();

        b1.displayBookDetails();
        r1.displayBookDetails();

        System.out.println("Total books: " + countTotalBooks(list));
    }
}
