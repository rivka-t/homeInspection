import java.util.ArrayList;
import java.util.List;

public class TaskService {

    public void funcDone(Task task) {
        task.setStatus(Status.DONE);
    }

    public Task serchByText(List<Task> tasks, String text) {
        return tasks.stream()
                .filter(t -> (t.getDescription() == text) || t.getTitle() == text)
                .findFirst()
                .orElse(null);
    }

    public List<Task> sotedListByStatus(List<Task> tasks) {

        List<Task> newTasks = new ArrayList<>();
        int len = tasks.getLast().getId();
        for (int i = 0; i < len; i++) {
            if (tasks.get(i).getStatus() == Status.NEW) {
                newTasks.add(tasks.get(i));
            }
        }
        for (int i = 0; i < len; i++) {
            if (tasks.get(i).getStatus() == Status.IN_PROGRESS) {
                newTasks.add(tasks.get(i));
            }
        }
        for (int i = 0; i < len; i++) {
            if (tasks.get(i).getStatus() == Status.DONE) {
                newTasks.add(tasks.get(i));
            }
        }

        return newTasks;
    }

}
