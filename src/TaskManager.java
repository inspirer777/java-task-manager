import java.util.ArrayList;
import java.util.List;

public class TaskManager { // کلاس مدیریت کننده لیست تسک‌ها

    private List<Task> tasks = new ArrayList<>(); // لیست همه تسک‌های ایجاد شده
    private int nextId = 1; // شمارنده برای تولید شناسه یکتای تسک بعدی

    public void addTask(String title, String description, String status) { // افزودن تسک جدید به لیست
        Task task = new Task(nextId, title, description, status); // ساخت شیء تسک جدید با شناسه فعلی
        tasks.add(task); // اضافه کردن تسک به لیست
        nextId++; // افزایش شناسه برای تسک بعدی
        System.out.println("Task added: " + task); // چاپ پیام موفقیت همراه با جزئیات تسک
    }

    public void showAllTasks() { // نمایش همه تسک‌های موجود
        if (tasks.isEmpty()) { // اگر هنوز هیچ تسکی ثبت نشده باشد
            System.out.println("No tasks yet."); // پیام خالی بودن لیست
            return; // خروج از متد
        }
        for (Task task : tasks) { // حلقه روی همه تسک‌ها
            System.out.println(task); // چاپ هر تسک با استفاده از متد toString
        }
    }

    public boolean deleteTask(int id) { // حذف تسک بر اساس شناسه
        for (Task task : tasks) { // جست‌وجو در لیست تسک‌ها
            if (task.getId() == id) { // اگر تسکی با این شناسه پیدا شود
                tasks.remove(task); // حذف تسک از لیست
                System.out.println("Task removed: " + task); // چاپ پیام حذف موفق
                return true; // برگرداندن true به معنای موفقیت‌آمیز بودن حذف
            }
        }
        System.out.println("Task with id " + id + " not found."); // اگر تسک با این شناسه پیدا نشود
        return false; // برگرداندن false یعنی حذف انجام نشد
    }
}