import java.io.*;
import java.util.*;

// -------------------------------
// Abstraction
// -------------------------------
abstract class Feedback {
    private String company;
    private String product;
    private String message;

    public Feedback(String company, String product, String message) {
        this.company = company;
        this.product = product;
        this.message = message;
    }

    public String getCompany() {
        return company;
    }

    public String getProduct() {
        return product;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "[" + getType() + "] " + company + " - " + product + " : " + message;
    }

    // Convert feedback to a simple line for saving in file
    public String toFileString() {
        return getType() + "|" + company + "|" + product + "|" + message;
    }

    // Create feedback object from a line in file
    public static Feedback fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 4) return null;
        String type = parts[0];
        String company = parts[1];
        String product = parts[2];
        String message = parts[3];

        switch (type) {
            case "Review":
                return new Review(company, product, message);
            case "Ranking":
                return new Ranking(company, product, message);
            case "Complaint":
                return new Complaint(company, product, message);
            default:
                return null;
        }
    }
}

// -------------------------------
// Inheritance
// -------------------------------
class Review extends Feedback {
    public Review(String company, String product, String message) {
        super(company, product, message);
    }

    @Override
    public String getType() {
        return "Review";
    }
}

class Ranking extends Feedback {
    public Ranking(String company, String product, String message) {
        super(company, product, message);
    }

    @Override
    public String getType() {
        return "Ranking";
    }
}

class Complaint extends Feedback {
    public Complaint(String company, String product, String message) {
        super(company, product, message);
    }

    @Override
    public String getType() {
        return "Complaint";
    }
}

// -------------------------------
// Manager Class
// -------------------------------
class ComplaintManager {
    private List<Feedback> feedbacks = new ArrayList<>();
    private String filename = "complaints.txt";

    public ComplaintManager() {
        loadData();
    }

    // Add feedback
    public void addFeedback(Feedback fb) {
        feedbacks.add(fb);
        saveData();
        System.out.println(fb.getType() + " saved successfully!");
    }

    // View feedback
    public void viewFeedback(String type) {
        if (feedbacks.isEmpty()) {
            System.out.println("No feedback available.");
            return;
        }
        for (Feedback fb : feedbacks) {
            if (type == null || fb.getType().equals(type)) {
                System.out.println(fb);
            }
        }
    }

    // Save feedbacks to file
    private void saveData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Feedback fb : feedbacks) {
                bw.write(fb.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load feedbacks from file
    private void loadData() {
        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Feedback fb = Feedback.fromFileString(line);
                if (fb != null) feedbacks.add(fb);
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}

// -------------------------------
// Main Program
// -------------------------------
public class ComplaintManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ComplaintManager manager = new ComplaintManager();

        String[] products = {"toys", "powder", "shampoo", "dress"};
        String[] companies = {"johnson", "fairy days", "dons", "kosin"};

        while (true) {
            System.out.println("\n===== Complaint Management System =====");
            System.out.println("1. Add Review");
            System.out.println("2. Add Ranking");
            System.out.println("3. Add Complaint");
            System.out.println("4. View All Feedback");
            System.out.println("5. View Reviews Only");
            System.out.println("6. View Rankings Only");
            System.out.println("7. View Complaints Only");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                case "2":
                case "3":
                    System.out.println("Available products: " + Arrays.toString(products));
                    System.out.print("Enter product: ");
                    String product = sc.nextLine();

                    System.out.println("Available companies: " + Arrays.toString(companies));
                    System.out.print("Enter company: ");
                    String company = sc.nextLine();

                    System.out.print("Enter your message (or ranking number): ");
                    String message = sc.nextLine();

                    Feedback fb;
                    if (choice.equals("1")) {
                        fb = new Review(company, product, message);
                    } else if (choice.equals("2")) {
                        fb = new Ranking(company, product, message);
                    } else {
                        fb = new Complaint(company, product, message);
                    }
                    manager.addFeedback(fb);
                    break;

                case "4":
                    manager.viewFeedback(null);
                    break;
                case "5":
                    manager.viewFeedback("Review");
                    break;
                case "6":
                    manager.viewFeedback("Ranking");
                    break;
                case "7":
                    manager.viewFeedback("Complaint");
                    break;
                case "8":
                    System.out.println("Exiting system...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}
