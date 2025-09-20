import java.util.ArrayList;
import java.util.Scanner;

// Custom Book class
class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author;
    }
}

public class SwatiLibrary {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("📚 Welcome to Swati's Library System!");

        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid option (1-5): ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author name: ");
                    String author = scanner.nextLine();
                    library.add(new Book(title, author));
                    System.out.println("✅ \"" + title + "\" added successfully!");
                    break;

                case 2:
                    if (library.isEmpty()) {
                        System.out.println("Library is empty!");
                    } else {
                        System.out.println("\n--- Books in Library ---");
                        for (int i = 0; i < library.size(); i++) {
                            System.out.println((i + 1) + ". " + library.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    for (Book book : library) {
                        if (book.title.toLowerCase().contains(searchTitle)) {
                            System.out.println("Found: " + book);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("❌ No book found with that title.");
                    break;

                case 4:
                    System.out.print("Enter title to remove: ");
                    String removeTitle = scanner.nextLine().toLowerCase();
                    boolean removed = library.removeIf(b -> b.title.toLowerCase().contains(removeTitle));
                    if (removed) System.out.println("✅ Book(s) removed successfully!");
                    else System.out.println("❌ No book found with that title.");
                    break;

                case 5:
                    System.out.println("📖 Exiting Library System. Happy Reading!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Please select 1-5.");
            }

        } while (choice != 5);

        scanner.close();
    }
}

