import java.util.Scanner; // برای خواندن ورودی از کاربر

public class Main { // کلاس اصلی برنامه که از اینجا اجرا می‌شود

    public static void main(String[] args) { // متد main نقطه شروع اجرای برنامه
        TaskManager taskManager = new TaskManager(); // ساخت شیء مدیر تسک‌ها برای مدیریت لیست کارها
        Scanner scanner = new Scanner(System.in); // ساخت اسکنر برای خواندن ورودی از کنسول

        while (true) { // حلقه بی‌نهایت تا زمانی که کاربر گزینه خروج را انتخاب کند
            System.out.println("==== Task Manager ===="); // عنوان برنامه
            System.out.println("1. Add task"); // گزینه افزودن تسک جدید
            System.out.println("2. Show all tasks"); // گزینه نمایش همه تسک‌ها
            System.out.println("3. Delete task"); // گزینه حذف تسک
            System.out.println("0. Exit"); // گزینه خروج از برنامه
            System.out.print("Choose an option: "); // درخواست انتخاب از کاربر

            int choice = scanner.nextInt(); // خواندن شماره گزینه انتخابی از کاربر
            scanner.nextLine(); // consume newline  // حذف کاراکتر \n باقیمانده بعد از nextInt

            if (choice == 1) { // اگر کاربر گزینه 1 را انتخاب کرده باشد
                System.out.print("Title: "); // درخواست عنوان تسک
                String title = scanner.nextLine(); // خواندن عنوان از ورودی

                System.out.print("Description: "); // درخواست توضیحات تسک
                String description = scanner.nextLine(); // خواندن توضیحات از ورودی

                System.out.print("Status (TODO/IN_PROGRESS/DONE): "); // درخواست وضعیت اولیه تسک
                String status = scanner.nextLine(); // خواندن وضعیت از ورودی

                taskManager.addTask(title, description, status); // ارسال اطلاعات به TaskManager برای ساخت تسک جدید

            } else if (choice == 2) { // اگر گزینه 2 انتخاب شده باشد
                taskManager.showAllTasks(); // نمایش همه تسک‌ها

            } else if (choice == 3) { // اگر گزینه 3 انتخاب شده باشد
                System.out.print("Enter task id to delete: "); // درخواست شناسه تسکی که باید حذف شود
                int id = scanner.nextInt(); // خواندن شناسه از ورودی
                scanner.nextLine(); // consume newline  // حذف کاراکتر \n باقیمانده بعد از nextInt
                taskManager.deleteTask(id); // تلاش برای حذف تسک با شناسه داده شده

            } else if (choice == 0) { // اگر کاربر گزینه 0 را بزند
                System.out.println("Exiting..."); // چاپ پیام خروج
                break; // خروج از حلقه و پایان برنامه

            } else { // اگر هیچ‌کدام از گزینه‌های معتبر نباشد
                System.out.println("Invalid choice. Try again."); // پیام خطا برای انتخاب نامعتبر
            }
        }

        scanner.close(); // بستن اسکنر و آزاد کردن منبع ورودی
    }
}