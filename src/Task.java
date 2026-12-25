public class Task {

    private String description;
    private boolean completed;

    public Task(String description) {
        this.description = description;
        this.completed = false;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void complete() {
        completed = true;
    }

    public void display() {
        String status = completed ? "[DONE]" : "[TODO]";
        System.out.println(status + " " + description);
    }
}
