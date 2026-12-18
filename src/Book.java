
import java.util.List;
import java.util.ArrayList;

/**
 * Represents a book in the library.
 * Stores the title, author, ID, and keywords.
 *
 * @author Your Name
 * Class: CS1121, L0X
 * @version 1.0
 */
public class Book {

    // Instance variables
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    /**
     * Creates an empty book.
     */
    public Book() {
        title = "";
        author = "";
        id = 0;
        keywords = new ArrayList<>();
    }

    /**
     * Creates a book with the given information.
     *
     * @param title the book title
     * @param author the book author
     * @param id the book ID
     * @param keywords the book keywords
     */
    public Book(String title, String author, int id,
                List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = new ArrayList<>(keywords);
    }

    /**
     * Gets the book title.
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Gets the book author.
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Gets the book ID.
     * @return the ID
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the book keywords.
     * @return a copy of the keywords
     */
    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    /**
     * Changes the book title.
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Changes the book author.
     * @param author the new author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Changes the book ID.
     * @param id the new ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Changes the book keywords.
     * @param keywords the new keywords
     */
    public void setKeywords(List<String> keywords) {
        this.keywords = new ArrayList<>(keywords);
    }
}
