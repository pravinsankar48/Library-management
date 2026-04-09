public class Book {
    private String id;
    private String title;
    private String author;
    private String genre;
    private int totalCopies;
    private int issuedCopies;

    public Book(String id, String title, String author, String genre, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.issuedCopies = 0;
    }

    public int getAvailableCopies() {
        return totalCopies - issuedCopies;
    }

    public boolean isAvailable() {
        return getAvailableCopies() > 0;
    }

    public void issueOne() {
        if (isAvailable()) issuedCopies++;
    }

    public void returnOne() {
        if (issuedCopies > 0) issuedCopies--;
    }

    // Getters and Setters
    public String getId()           { return id; }
    public String getTitle()        { return title; }
    public String getAuthor()       { return author; }
    public String getGenre()        { return genre; }
    public int getTotalCopies()     { return totalCopies; }
    public int getIssuedCopies()    { return issuedCopies; }
    public void setTotalCopies(int n) { this.totalCopies = n; }

    @Override
    public String toString() {
        return String.format("[%s] %-35s | %-20s | %-12s | Copies: %d | Available: %d",
                id, title, author, genre, totalCopies, getAvailableCopies());
    }
}
