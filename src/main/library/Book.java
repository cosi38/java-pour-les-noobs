public class Book {

    private String title;
    private String author;
    private int year;
    private int isbn;
    
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = generateIsbn();
    }

    private int generateIsbn() {
        throw new UnsupportedOperationException("Unimplemented method 'generateIsbn'");
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                '}';
    }
}
