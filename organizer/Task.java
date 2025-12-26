public class Task {
    private String title;
    private String category;
    private boolean done;

    public Task(String title, String category) {
        this.title = title;
        this.category = category;
        this.done = false;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        done = true;
    }

    public void display(int index) {
        System.out.println(index + ". " + title +
                " | Kategori: " + category +
                " | Status: " + (done ? "Selesai" : "Belum"));
    }
}
