class LibraryBook extends BookItem {

    private boolean isAvailable = true;
    private String issuedTo = "None";
    private String description;

    
    public LibraryBook(String title, int bookId, String author) {
        super(title, bookId, author);
        this.description = "No description provided.";
    }

    
    public LibraryBook(String title, int bookId, String author, String description) {
        super(title, bookId, author);
        this.description = description;
    }

    
    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setIssuedTo(String issuedTo) {
        this.issuedTo = issuedTo;
    }

   
    @Override
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("ID: " + bookId);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
        System.out.println("Issued To: " + issuedTo);
        System.out.println("Description: " + description);
        System.out.println("------------------");
    }

   
    public void issueBook(String studentName) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println("Book issued to " + studentName);
        } else {
            System.out.println("Book already issued.");
        }
    }

    
    public void issueBook(String studentName, int issueDays) {
        issueBook(studentName);

        if (issueDays > MAX_ISSUE_DAYS) {
            System.out.println("Warning: Issue duration exceeds MAX_ISSUE_DAYS");
        }
    }

   
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            issuedTo = "None";
            System.out.println("Book returned.");
        } else {
            System.out.println("Book was not issued.");
        }
    }

    
    @Override
    public String toString() {
        return title + " (" + bookId + ") - " + author;
    }
}
