
public class Main {

    public static void main(String[] args) throws Exception {

        // Create a new library
        Library library = new Library();

        // Load books from the file
        library.loadBooks("librarybooks.txt");

        // Print all books
        System.out.println("BOOKS IN LIBRARY:");

        for (Book book : library.getAllBooks()) {
            System.out.println(book.getTitle());
            System.out.println(book.getAuthor());
            System.out.println(book.getId());
            System.out.println(book.getKeywords());
            System.out.println();
        }

        // Test searching by author
        System.out.println("\nTESTING AUTHOR SEARCH:");

        for (Book book : library.getAllBooksByAuthor("Frank Herbert")) {
            System.out.println(book.getTitle() + " - "
                    + book.getAuthor() + " - ID: " + book.getId());
        }

        // Test searching by ID
        System.out.println("\nTESTING ID SEARCH:");
        Book foundBook = library.getBookById(2);

        if (foundBook != null) {
            System.out.println(foundBook.getTitle());
        } else {
            System.out.println("Book not found.");
        }

        // Test searching by keyword
        System.out.println("\nTESTING KEYWORD SEARCH:");
        for (Book book : library.getAllBooksWithKeyword("Fantasy")) {
            System.out.println(book.getTitle());
        }

        // Test searching by part of a title
        System.out.println("\nTESTING TITLE SEARCH:");
        for (Book book : library.getAllBooksWithTitleLike("Harry Potter")) {
            System.out.println(book.getTitle());
        }

        // Test getting all unique keywords
        System.out.println("\nTESTING ALL KEYWORDS:");
        System.out.println(library.getAllKeywords());

        // Test removing a book
        System.out.println("\nTESTING REMOVE BOOK:");
        Book bookToRemove = library.getBookById(2);

        if (bookToRemove != null) {
            library.removeBook(bookToRemove);
        }

        System.out.println("Book with ID 2 after removal: "
                + library.getBookById(2));
    }
}
