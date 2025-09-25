// Library.java
import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void addBook(Book book) { books.add(book); }
    public void addUser(User user) { users.add(user); }

    public Book findBookById(String id) {
        for (Book b : books) if (b.getId().equals(id)) return b;
        return null;
    }

    public User findUserById(String id) {
        for (User u : users) if (u.getUserId().equals(id)) return u;
        return null;
    }

    public void issueBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        if (book != null && !book.isIssued()) {
            book.setIssued(true);
            System.out.println("Book issued!");
        } else {
            System.out.println("Book not available.");
        }
    }

    public void returnBook(String bookId) {
        Book book = findBookById(bookId);
        if (book != null && book.isIssued()) {
            book.setIssued(false);
            System.out.println("Book returned!");
        } else {
            System.out.println("Book not found or not issued.");
        }
    }

    public void showBooks() {
        for (Book b : books) System.out.println(b);
    }

    public void showUsers() {
        for (User u : users) System.out.println(u.getUserId() + " | " + u.getName());
    }

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nLibrary System Menu:");
            System.out.println("1. Add Book\n2. Add User\n3. Issue Book\n4. Return Book\n5. Show Books\n6. Show Users\n7. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                String id = sc.nextLine();
                System.out.print("Enter Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author: ");
                String author = sc.nextLine();
                library.addBook(new Book(id, title, author));
            }
            else if (choice == 2) {
                System.out.print("Enter User ID: ");
                String uid = sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                library.addUser(new User(uid, name));
            }
            else if (choice == 3) {
                System.out.print("Enter Book ID to issue: ");
                String bid = sc.nextLine();
                System.out.print("Enter User ID: ");
                String uid = sc.nextLine();
                library.issueBook(bid, uid);
            }
            else if (choice == 4) {
                System.out.print("Enter Book ID to return: ");
                String bid = sc.nextLine();
                library.returnBook(bid);
            }
            else if (choice == 5) library.showBooks();
            else if (choice == 6) library.showUsers();
            else if (choice == 7) break;
        }

        sc.close();
        System.out.println("Exiting Library Management System.");
    }
}
