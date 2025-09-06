import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Book {
    private static int nextId = 1;
    private final int id;
    private String title;
    private String author;

    public Book(String title, String author) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }

    @Override
    public String toString() {
        return String.format("Book{id=%d, title='%s', author='%s'}", id, title, author);
    }
}

class Library {
    private final Map<Integer, Book> books = new HashMap<>();

    public void addBook(String title, String author) {
        Book book = new Book(title, author);
        books.put(book.getId(), book);
        System.out.println("Added: " + book);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(int id) {
        return books.get(id);
    }

    public boolean removeBook(int id) {
        return books.remove(id) != null;
    }
}

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook("1984", "George Orwell");
        library.addBook("To Kill a Mockingbird", "Harper Lee");

        System.out.println("\nAll books:");
        for (Book b : library.getAllBooks()) {
            System.out.println(b);
        }

        int searchId = 1;
        System.out.println("\nGet book by id " + searchId + ":");
        Book found = library.getBookById(searchId);
        System.out.println(found != null ? found : "Book not found");

        int removeId = 2;
        boolean removed = library.removeBook(removeId);
        System.out.println("\nRemove book id " + removeId + ": " + (removed ? "success" : "failed"));

        System.out.println("\nAfter removal, all books:");
        for (Book b : library.getAllBooks()) {
            System.out.println(b);
        }
    }
}
