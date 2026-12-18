
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Set;

/**
 * The Library class. Handles storing and searching for books.
 * Kierston Furness
 * Knfurnes@mtu.edu
 * 12/15/2026
 */

public class Library {

    // Instance variable
    private List<Book> books;

    // Default constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Constructor with a list of books
    public Library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    // Returns a copy of all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Removes a book
    public void removeBook(Book book) {
        books.remove(book);
    }

    // Finds a book using its ID
    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    // Gets all keywords without duplicates
    public List<String> getAllKeywords() {
        List<String> keywords = new ArrayList<>();

        for (Book book : books) {
            keywords.addAll(book.getKeywords());
        }

        return new ArrayList<>(Set.copyOf(keywords));
    }

    // Finds books by author
    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    // Finds books by keyword
    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            for (String word : book.getKeywords()) {
                if (word.trim().equalsIgnoreCase(keyword)) {
                    result.add(book);
                    break;
                }
            }
        }

        return result;
    }

    // Finds books with a matching title
    public List<Book> getAllBooksWithTitleLike(String search) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(search.toLowerCase())) {
                result.add(book);
            }
        }

        return result;
    }

    // Loads books from a file
    public void loadBooks(String filename) throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));

        int numberOfBooks = Integer.parseInt(input.nextLine().trim());

        for (int i = 0; i < numberOfBooks; i++) {
            int id = Integer.parseInt(input.nextLine().trim());
            String title = input.nextLine();
            String author = input.nextLine();

            String keywordLine = input.nextLine();
            String[] keywordArray = keywordLine.split(",");

            List<String> keywords = new ArrayList<>();

            for (String keyword : keywordArray) {
                keywords.add(keyword.trim());
            }

            Book book = new Book(title, author, id, keywords);
            books.add(book);
        }

        input.close();
    }
}
