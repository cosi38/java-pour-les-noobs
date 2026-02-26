import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String title) {
        books.removeIf(book -> book.getTitle().equalsIgnoreCase(title));
    }

    public void findBooks(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
            }
        }
    }

    public void findBooksByAuthor(String author) {
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
            }
        }
    }

    public void findBooksByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
            }
        }
    }

    public void findBooksByYear(int year) {
        for (Book book : books) {
            if (book.getYear() == year) {
                System.out.println(book);
            }
        }
    }

    public void findBooksByIsbn(int isbn) {
        for (Book book : books) {
            if (book.getIsbn() == isbn) {
                System.out.println(book);
            }
        }
    }
  
    public void displayBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
