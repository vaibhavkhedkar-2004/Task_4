import java.io.*;
import java.util.Scanner;

public class NotesApp {

    // Method to write notes
    public static void writeNotes(Scanner sc) {  
        try {
            FileWriter fw = new FileWriter("notes.txt", true); // append mode

            System.out.println("Enter your note (type 'exit' to stop):");

            while (true) {
                String note = sc.nextLine();
                if (note.equalsIgnoreCase("exit")) {
                    break;
                }
                fw.write(note + "\n");
            }

            fw.close();
            System.out.println(" Notes saved successfully!\n");
        } catch (IOException e) {
            System.out.println(" Error writing file: " + e.getMessage());
        }
    }

    // Method to read notes
    public static void readNotes() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("notes.txt"));
            String line;

            System.out.println("\n Your Notes:");
            while ((line = br.readLine()) != null) {
                System.out.println("- " + line);
            }

            br.close();
        } catch (FileNotFoundException e) {
            System.out.println(" No notes found! Please write notes first.");
        } catch (IOException e) {
            System.out.println(" Error reading file: " + e.getMessage());
        }
    }

    // Main Method with Menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Notes Application =====");
            System.out.println("1. Write Notes");
            System.out.println("2. Read Notes");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeNotes(sc); 
                    break;
                case 2:
                    readNotes();
                    break;
                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        } while (choice != 3);

        sc.close(); //
    }
}

