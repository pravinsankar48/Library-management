public class Member {
    private String id;
    private String name;
    private String email;
    private int activeIssues;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.activeIssues = 0;
    }

    public void incrementIssues() { activeIssues++; }
    public void decrementIssues() { if (activeIssues > 0) activeIssues--; }

    // Getters
    public String getId()       { return id; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public int getActiveIssues(){ return activeIssues; }

    @Override
    public String toString() {
        return String.format("[%s] %-20s | Email: %-25s | Active Issues: %d",
                id, name, email, activeIssues);
    }
}
