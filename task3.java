package JavaDeveloper_INTERNSHIP;
import java.util.*;

// Book class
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

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean issued) { isIssued = issued; }

    @Override
    public String toString() {
        return id + " - " + title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }
}

// User class
class User {
    private int id;
    private String name;
    private List<Book> issuedBooks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Book> getIssuedBooks() { return issuedBooks; }

    public void issueBook(Book b) {
        issuedBooks.add(b);
    }

    public void returnBook(Book b) {
        issuedBooks.remove(b);
    }

    @Override
    public String toString() {
        return id + " - " + name + " | Books Issued: " + issuedBooks.size();
    }
}

// Library class
class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void addUser(User u) {
        users.add(u);
    }

    public void displayAllBooks() {
        books.forEach(System.out::println);
    }

    public void displayAllUsers() {
        users.forEach(System.out::println);
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null || user == null) {
            System.out.println("Book/User not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Book is already issued!");
        } else {
            book.setIssued(true);
            user.issueBook(book);
            System.out.println("Book issued successfully to " + user.getName());
        }
    }

    public void returnBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null || user == null) {
            System.out.println("Book/User not found!");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("Book is not issued!");
        } else {
            book.setIssued(false);
            user.returnBook(book);
            System.out.println("Book returned successfully by " + user.getName());
        }
    }

    private Book findBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }
}

// Main class
public class task3 {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook(new Book(1, "Java Programming", "James Gosling"));
        lib.addBook(new Book(2, "Effective Java", "Joshua Bloch"));

        lib.addUser(new User(1, "Aman"));
        lib.addUser(new User(2, "Ravi"));

        System.out.println("All Books:");
        lib.displayAllBooks();

        System.out.println("\nIssuing Book ID 1 to User ID 1:");
        lib.issueBook(1, 1);

        System.out.println("\nAll Books after issuing:");
        lib.displayAllBooks();

        System.out.println("\nReturning Book ID 1 from User ID 1:");
        lib.returnBook(1, 1);

        System.out.println("\nAll Books after return:");
        lib.displayAllBooks();
    }
}