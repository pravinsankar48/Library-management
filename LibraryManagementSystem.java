import java.time.LocalDate;
import java.util.*;

/**
 * Library Management System
 * Author: Pravinsankar A.G
 * Tech: Java OOP, Collections, ArrayList, HashMap
 *
 * Features:
 *  - Book CRUD (Add, View, Search, Delete)
 *  - Member CRUD (Add, View, Remove)
 *  - Issue & Return workflow
 *  - Fine calculation (₹2/day overdue)
 *  - Summary dashboard
 */
public class LibraryManagementSystem {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<IssueRecord> issues = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int issueCounter = 1;

    // ─────────────────────────────────────────────
    // SEED DATA
    // ─────────────────────────────────────────────
    public LibraryManagementSystem() {
        books.add(new Book("B001", "Clean Code", "Robert C. Martin", "Programming", 3));
        books.add(new Book("B002", "The Pragmatic Programmer", "David Thomas", "Programming", 2));
        books.add(new Book("B003", "Introduction to Algorithms", "CLRS", "DSA", 4));
        books.add(new Book("B004", "Database System Concepts", "Silberschatz", "Database", 2));

        members.add(new Member("M001", "Arun Kumar", "arun@email.com"));
        members.add(new Member("M002", "Priya Devi", "priya@email.com"));
        members.add(new Member("M003", "Ravi Raj", "ravi@email.com"));
    }

    // ─────────────────────────────────────────────
    // MAIN MENU
    // ─────────────────────────────────────────────
    public void start() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     📚 LIBRARY MANAGEMENT SYSTEM         ║");
        System.out.println("║        Pravinsankar A.G — Java           ║");
        System.out.println("╚══════════════════════════════════════════╝");

        while (true) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> bookMenu();
                case 2 -> memberMenu();
                case 3 -> issueMenu();
                case 4 -> returnMenu();
                case 5 -> viewAllIssues();
                case 6 -> printDashboard();
                case 0 -> { System.out.println("\n✅ Goodbye!"); return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MAIN MENU            │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. 📖 Book Management       │");
        System.out.println("│  2. 👥 Member Management     │");
        System.out.println("│  3. 📤 Issue Book            │");
        System.out.println("│  4. 📥 Return Book           │");
        System.out.println("│  5. 📋 View All Issues       │");
        System.out.println("│  6. 📊 Dashboard             │");
        System.out.println("│  0. 🚪 Exit                  │");
        System.out.println("└─────────────────────────────┘");
    }

    // ─────────────────────────────────────────────
    // BOOK MANAGEMENT
    // ─────────────────────────────────────────────
    private void bookMenu() {
        while (true) {
            System.out.println("\n── BOOK MANAGEMENT ──");
            System.out.println("1. View All Books");
            System.out.println("2. Add Book");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("0. Back");
            int c = readInt("Choice: ");
            switch (c) {
                case 1 -> viewAllBooks();
                case 2 -> addBook();
                case 3 -> searchBook();
                case 4 -> deleteBook();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void viewAllBooks() {
        System.out.println("\n📖 ALL BOOKS (" + books.size() + " total)");
        System.out.println("─".repeat(90));
        if (books.isEmpty()) { System.out.println("No books found."); return; }
        books.forEach(System.out::println);
    }

    private void addBook() {
        System.out.println("\n── ADD BOOK ──");
        String id = readString("Book ID (e.g. B005): ").toUpperCase();
        if (findBook(id) != null) { System.out.println("❌ Book ID already exists."); return; }
        String title  = readString("Title: ");
        String author = readString("Author: ");
        String genre  = readString("Genre: ");
        int copies    = readInt("Number of copies: ");
        books.add(new Book(id, title, author, genre, copies));
        System.out.println("✅ Book \"" + title + "\" added successfully!");
    }

    private void searchBook() {
        System.out.println("\n── SEARCH BOOK ──");
        String query = readString("Search (title / author / ID): ").toLowerCase();
        List<Book> results = books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query)
                        || b.getAuthor().toLowerCase().contains(query)
                        || b.getId().toLowerCase().contains(query))
                .toList();
        if (results.isEmpty()) System.out.println("❌ No results found.");
        else results.forEach(System.out::println);
    }

    private void deleteBook() {
        System.out.println("\n── DELETE BOOK ──");
        viewAllBooks();
        String id = readString("Enter Book ID to delete: ").toUpperCase();
        Book b = findBook(id);
        if (b == null) { System.out.println("❌ Book not found."); return; }
        if (b.getIssuedCopies() > 0) { System.out.println("❌ Cannot delete — " + b.getIssuedCopies() + " copies currently issued."); return; }
        books.remove(b);
        System.out.println("✅ Book " + id + " deleted.");
    }

    // ─────────────────────────────────────────────
    // MEMBER MANAGEMENT
    // ─────────────────────────────────────────────
    private void memberMenu() {
        while (true) {
            System.out.println("\n── MEMBER MANAGEMENT ──");
            System.out.println("1. View All Members");
            System.out.println("2. Add Member");
            System.out.println("3. Remove Member");
            System.out.println("0. Back");
            int c = readInt("Choice: ");
            switch (c) {
                case 1 -> viewAllMembers();
                case 2 -> addMember();
                case 3 -> removeMember();
                case 0 -> { return; }
                default -> System.out.println("❌ Invalid option.");
            }
        }
    }

    private void viewAllMembers() {
        System.out.println("\n👥 ALL MEMBERS (" + members.size() + " total)");
        System.out.println("─".repeat(70));
        if (members.isEmpty()) { System.out.println("No members found."); return; }
        members.forEach(System.out::println);
    }

    private void addMember() {
        System.out.println("\n── ADD MEMBER ──");
        String id = readString("Member ID (e.g. M004): ").toUpperCase();
        if (findMember(id) != null) { System.out.println("❌ Member ID already exists."); return; }
        String name  = readString("Name: ");
        String email = readString("Email: ");
        members.add(new Member(id, name, email));
        System.out.println("✅ Member \"" + name + "\" added!");
    }

    private void removeMember() {
        System.out.println("\n── REMOVE MEMBER ──");
        viewAllMembers();
        String id = readString("Enter Member ID to remove: ").toUpperCase();
        Member m = findMember(id);
        if (m == null) { System.out.println("❌ Member not found."); return; }
        if (m.getActiveIssues() > 0) { System.out.println("❌ Cannot remove — member has " + m.getActiveIssues() + " active issue(s)."); return; }
        members.remove(m);
        System.out.println("✅ Member " + id + " removed.");
    }

    // ─────────────────────────────────────────────
    // ISSUE BOOK
    // ─────────────────────────────────────────────
    private void issueMenu() {
        System.out.println("\n── ISSUE BOOK ──");

        // Show available books
        System.out.println("\nAvailable Books:");
        books.stream().filter(Book::isAvailable).forEach(System.out::println);
        if (books.stream().noneMatch(Book::isAvailable)) {
            System.out.println("❌ No books available right now."); return;
        }

        String bookId = readString("\nEnter Book ID: ").toUpperCase();
        Book book = findBook(bookId);
        if (book == null) { System.out.println("❌ Book not found."); return; }
        if (!book.isAvailable()) { System.out.println("❌ No available copies."); return; }

        // Show members
        System.out.println("\nMembers:");
        members.forEach(System.out::println);
        String memberId = readString("Enter Member ID: ").toUpperCase();
        Member member = findMember(memberId);
        if (member == null) { System.out.println("❌ Member not found."); return; }

        int dueDays = readInt("Due in how many days? (default 14): ");
        if (dueDays <= 0) dueDays = 14;

        String issueId = "I" + String.format("%03d", issueCounter++);
        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate   = issueDate.plusDays(dueDays);

        book.issueOne();
        member.incrementIssues();
        issues.add(new IssueRecord(issueId, bookId, memberId, issueDate, dueDate));

        System.out.println("\n✅ Book Issued!");
        System.out.println("   Issue ID : " + issueId);
        System.out.println("   Book     : " + book.getTitle());
        System.out.println("   Member   : " + member.getName());
        System.out.println("   Due Date : " + dueDate);
        System.out.println("   Fine     : ₹2/day after due date");
    }

    // ─────────────────────────────────────────────
    // RETURN BOOK
    // ─────────────────────────────────────────────
    private void returnMenu() {
        System.out.println("\n── RETURN BOOK ──");
        List<IssueRecord> active = issues.stream().filter(i -> !i.isReturned()).toList();
        if (active.isEmpty()) { System.out.println("No active issues."); return; }

        System.out.println("\nActive Issues:");
        System.out.println("─".repeat(100));
        active.forEach(System.out::println);

        String issueId = readString("\nEnter Issue ID to return: ").toUpperCase();
        IssueRecord record = issues.stream()
                .filter(i -> i.getIssueId().equals(issueId) && !i.isReturned())
                .findFirst().orElse(null);

        if (record == null) { System.out.println("❌ Issue ID not found or already returned."); return; }

        int fine = record.calculateFine();
        record.markReturned();

        Book book = findBook(record.getBookId());
        Member member = findMember(record.getMemberId());
        if (book != null) book.returnOne();
        if (member != null) member.decrementIssues();

        System.out.println("\n✅ Book Returned Successfully!");
        if (book != null) System.out.println("   Book   : " + book.getTitle());
        if (member != null) System.out.println("   Member : " + member.getName());
        System.out.println("   Fine   : " + (fine > 0 ? "₹" + fine + " collected" : "None"));
    }

    // ─────────────────────────────────────────────
    // VIEW ALL ISSUES
    // ─────────────────────────────────────────────
    private void viewAllIssues() {
        System.out.println("\n📋 ALL ISSUE RECORDS (" + issues.size() + " total)");
        System.out.println("─".repeat(100));
        if (issues.isEmpty()) { System.out.println("No records."); return; }
        issues.forEach(System.out::println);
    }

    // ─────────────────────────────────────────────
    // DASHBOARD
    // ─────────────────────────────────────────────
    private void printDashboard() {
        int totalAvailable = books.stream().mapToInt(Book::getAvailableCopies).sum();
        long totalIssued   = issues.stream().filter(i -> !i.isReturned()).count();
        long overdue       = issues.stream().filter(IssueRecord::isOverdue).count();
        int totalFine      = issues.stream().filter(i -> !i.isReturned()).mapToInt(IssueRecord::calculateFine).sum();

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║         📊 DASHBOARD              ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("║  Total Books       : %-10d  ║%n", books.size());
        System.out.printf("║  Available Copies  : %-10d  ║%n", totalAvailable);
        System.out.printf("║  Currently Issued  : %-10d  ║%n", totalIssued);
        System.out.printf("║  Overdue Books     : %-10d  ║%n", overdue);
        System.out.printf("║  Total Members     : %-10d  ║%n", members.size());
        System.out.printf("║  Outstanding Fine  : ₹%-9d  ║%n", totalFine);
        System.out.println("╚══════════════════════════════════╝");
    }

    // ─────────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────────
    private Book findBook(String id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    private Member findMember(String id) {
        return members.stream().filter(m -> m.getId().equals(id)).findFirst().orElse(null);
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(scanner.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
            }
        }
    }

    // ─────────────────────────────────────────────
    // ENTRY POINT
    // ─────────────────────────────────────────────
    public static void main(String[] args) {
        new LibraryManagementSystem().start();
    }
}
