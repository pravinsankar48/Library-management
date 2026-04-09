import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueRecord {
    private String issueId;
    private String bookId;
    private String memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private boolean returned;

    private static final int FINE_PER_DAY = 2; // ₹2 per day

    public IssueRecord(String issueId, String bookId, String memberId, LocalDate issueDate, LocalDate dueDate) {
        this.issueId = issueId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returned = false;
    }

    public int calculateFine() {
        if (returned) return 0;
        long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        return daysLate > 0 ? (int) daysLate * FINE_PER_DAY : 0;
    }

    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
    }

    public void markReturned() { this.returned = true; }

    // Getters
    public String getIssueId()   { return issueId; }
    public String getBookId()    { return bookId; }
    public String getMemberId()  { return memberId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate()   { return dueDate; }
    public boolean isReturned()  { return returned; }

    @Override
    public String toString() {
        String status = returned ? "Returned" : (isOverdue() ? "OVERDUE" : "Active");
        String fineStr = returned ? "None" : (calculateFine() > 0 ? "₹" + calculateFine() : "None");
        return String.format("[%s] Book: %-6s | Member: %-6s | Issued: %s | Due: %s | Status: %-8s | Fine: %s",
                issueId, bookId, memberId, issueDate, dueDate, status, fineStr);
    }
}
