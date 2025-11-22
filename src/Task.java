public class Task { // کلاس وظیفه که اطلاعات هر کار را نگه می‌دارد
    private int id; // شناسه یکتا برای هر تسک
    private String title; // عنوان تسک
    private String description; // توضیحات مربوط به تسک
    private String status; // وضعیت تسک، مثل "TODO", "IN_PROGRESS", "DONE"

    public Task(int id, String title, String description, String status) { // سازنده برای مقداردهی اولیه فیلدها
        this.id = id; // تنظیم شناسه
        this.title = title; // تنظیم عنوان
        this.description = description; // تنظیم توضیحات
        this.status = status; // تنظیم وضعیت
    }

    public int getId() { // متد گرفتن شناسه تسک
        return id;
    }

    public String getTitle() { // متد گرفتن عنوان تسک
        return title;
    }

    public String getDescription() { // متد گرفتن توضیحات تسک
        return description;
    }

    public String getStatus() { // متد گرفتن وضعیت فعلی تسک
        return status;
    }

    @Override
    public String toString() { // تبدیل شیء تسک به رشته برای چاپ در خروجی
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}