import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class representing a Book
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Title: %-25s | Author: %-20s | Status: %s",
                id, title, author, (isIssued ? "Issued" : "Available"));
    }
}

// Class managing the Library operations
class Library {
    private List<Book> books = new ArrayList<>();

    // Add a new book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Issue a book
    public void issueBook(int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " not found.");
        } else if (book.isIssued()) {
            System.out.println("Error: Book is already issued to someone else.");
        } else {
            book.setIssued(true);
            System.out.println("Success: Book '" + book.getTitle() + "' issued successfully!");
        }
    }

    // Return a book
    public void returnBook(int bookId) {
        Book book = findBook(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " not found.");
        } else if (!book.isIssued()) {
            System.out.println("Error: Book was not issued.");
        } else {
            book.setIssued(false);
            System.out.println("Success: Book '" + book.getTitle() + "' returned successfully!");
        }
    }

    // Helper method to find a book by ID
    private Book findBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book;
            }
        }
        return null;
    }
}

// Main execution class
public class LibraryManagementApp {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        // Pre-populating some initial data
        library.addBook(new Book(101, "it", "stephen king"));
        library.addBook(new Book(102, "Twisted heart", "rithvik"));
        library.addBook(new Book(103, "never again", "harijith"));

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();
                    library.issueBook(issueId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    library.returnBook(returnId);
                    break;

                case 5:
                    System.out.println("Exiting the application. Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        }
    }
}