import java.util.ArrayList;
import java.util.List;

public class Task {
    private int Id;
    private String Title;
    private String Description;
    private Status status;
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task(int id, String title, String description, Status status) {
        this.Id = id;
        this.Title = title;
        this.Description = description;
        this.status = status;
    }

    public int getId() {
        return Id;
    }

    public String getTitle() {
        return Title;
    }

    public String getDescription() {
        return Description;
    }

    public Status getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.Title = title;
    }

    public void setDescription(String description) {
        this.Description = description;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Task addTask(String title, String description) {
        Task task = new Task(nextId++, title, description, Status.NEW);
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean updateTask(int id, String title, String description, Status status) {
        Task task = getTaskById(id);
        if (task == null)
            return false;

        task.setTitle(Title);
        task.setDescription(description);
        task.setStatus(status);
        return true;
    }

    public boolean deleteTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

}
