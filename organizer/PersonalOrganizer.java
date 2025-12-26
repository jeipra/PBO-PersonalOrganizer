import java.util.ArrayList;
import java.util.Scanner;

public class PersonalOrganizer {
    private ArrayList<Task> tasks;
    private Scanner input;

    public PersonalOrganizer() {
        tasks = new ArrayList<>();
        input = new Scanner(System.in);
    }

    public void addTask() {
        System.out.print("Judul tugas     : ");
        String title = input.nextLine();

        System.out.print("Kategori tugas  : ");
        String category = input.nextLine();

        tasks.add(new Task(title, category));
        System.out.println(">> Tugas berhasil ditambahkan!\n");
    }

    public void showTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas.");
            return;
        }

        System.out.println("\n=== DAFTAR TUGAS ===");
        for (int i = 0; i < tasks.size(); i++) {
            tasks.get(i).display(i + 1);
        }
    }

    public void deleteTask() {
        showTasks();
        if (tasks.isEmpty()) return;

        System.out.print("Pilih nomor tugas yang ingin dihapus: ");
        int idx = input.nextInt();
        input.nextLine();

        if (idx < 1 || idx > tasks.size()) {
            System.out.println("Nomor tidak valid!");
        } else {
            tasks.remove(idx - 1);
            System.out.println("Tugas berhasil dihapus.");
        }
    }

    public void menu() {
        int pilih;

        do {
            System.out.println("\n===== PERSONAL ORGANIZER =====");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Semua Tugas");
            System.out.println("3. Hapus Tugas");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1 -> addTask();
                case 2 -> showTasks();
                case 3 -> deleteTask();
                case 4 -> System.out.println("Keluar dari program...");
                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 4);
    }
}
