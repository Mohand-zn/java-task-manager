import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Task> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Add a task");
            System.out.println("2. View tasks");
            System.out.println("3. Complete a task");
            System.out.println("4. Delete a task");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter task description: ");
                    String description = scanner.nextLine();

                    tasks.add(new Task(description));
                    System.out.println("Task added!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            tasks.get(i).display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number: ");
                    int completeNumber = scanner.nextInt();

                    if (completeNumber >= 1 && completeNumber <= tasks.size()) {
                        tasks.get(completeNumber - 1).complete();
                        System.out.println("Task completed!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;

                case 4:
                    System.out.print("Enter task number: ");
                    int deleteNumber = scanner.nextInt();

                    if (deleteNumber >= 1 && deleteNumber <= tasks.size()) {
                        tasks.remove(deleteNumber - 1);
                        System.out.println("Task deleted!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
