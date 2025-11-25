public enum Status { NEW, IN_PROGRESS, DONE }

public class Task {
    private int Id;
    private String Title;
    private String description;
    private Status status;
    private List<Task> tasks = new ArrayList <> ();
    private int nextId = 1;

    public Task(int id, String title, String description, Status status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public Status getStatus() {
        return id;
    }



    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatus(Status status) {
        this.status = status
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


    public boolean updateTask(int id, String title, String description, TaskStatus status) {
        Task task = getTaskById(id);
        if (task == null) return false;

        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(status);
        return true;
    }


    public boolean deleteTask(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }


}

