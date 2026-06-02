import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // View Books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Update Book
    public void updateBook(int id, String newTitle, String newAuthor) {

        for (Book book : books) {

            if (book.getId() == id) {
                book.setTitle(newTitle);
                book.setAuthor(newAuthor);

                System.out.println("Book updated successfully!");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Delete Book
    public void deleteBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                books.remove(book);

                System.out.println("Book deleted successfully!");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Issue Book
    public void issueBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isIssued()) {
                    book.issueBook();
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return Book
    public void returnBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Search Book
public void searchBook(String title) {

    boolean found = false;

    for (Book book : books) {

        if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
            book.displayBook();
            found = true;
        }
    }

    if (!found) {
        System.out.println("Book not found.");
    }
}
}