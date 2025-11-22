# Task Manager (Console Application)

## Overview (English)

This project is a simple **console-based Task Manager** written in Java. It allows you to:

- **Add** new tasks with a title, description, and status
- **View** (list) all existing tasks
- **Delete** a task by its ID

The focus of this project is to demonstrate:

- Basic **object-oriented programming (OOP)** in Java
- Working with **classes** and **objects** (`Task`, `TaskManager`, `Main`)
- Using **collections** (`List` and `ArrayList`)
- Reading user input from the **console** with `Scanner`

---

## Project Structure

```text
untitled/
├─ src/
│  ├─ Main.java         // Entry point of the application (user interface / menu)
│  ├─ Task.java         // Model class representing a single task
│  └─ TaskManager.java  // Manages the collection of tasks
└─ README.md            // Project documentation
```

- **`Main.java`**
  - Contains the `main` method.
  - Shows a **text menu** in the console.
  - Reads user input and calls methods on `TaskManager`.

- **`Task.java`**
  - Represents a **single task**.
  - Fields: `id`, `title`, `description`, `status`.
  - Provides getters and an overridden `toString()` for display.

- **`TaskManager.java`**
  - Holds a `List<Task>` and an `int nextId`.
  - Can **add**, **show**, and **delete** tasks.

---

## Requirements

- **JDK 8+** (Java 8 or higher)
- A Java-compatible IDE or tools, for example:
  - IntelliJ IDEA
  - Eclipse
  - VS Code with Java extensions

You can also compile and run the project using the command line if the JDK is installed and configured in your `PATH`.

---

## How to Run (Using IDE)

1. **Open the project** in your IDE (for example IntelliJ IDEA).
2. Make sure the **project SDK/JDK** is set correctly.
3. In the `src` folder, open `Main.java`.
4. Run the `main` method of the `Main` class.
5. The menu will appear in the console:

   ```text
   ==== Task Manager ====
   1. Add task
   2. Show all tasks
   3. Delete task
   0. Exit
   Choose an option:
   ```

6. Type the number of the option you want and press **Enter**.

---

## How to Run (Using Command Line)

From the project root (`untitled/`), you can compile and run the program with the JDK commands.

```bash
# Compile
javac -d out src\Task.java src\TaskManager.java src\Main.java

# Run
cd out
java Main
```

> Note (Windows): you can run the above commands in **Command Prompt** or **PowerShell** (paths may need quotes if they contain spaces).

---

## Usage Examples

### 1. Add a Task

- Choose option `1` from the menu.
- Enter a **title**, for example: `Study Java`.
- Enter a **description**, for example: `Read OOP chapter`.
- Enter a **status**, for example: `TODO`.

The program will display something like:

```text
Task added: Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
```

### 2. Show All Tasks

- Choose option `2`.
- All tasks stored in memory will be printed, for example:

```text
Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
Task{id=2, title='Gym', description='Leg day workout', status='IN_PROGRESS'}
```

### 3. Delete a Task

- Choose option `3`.
- Enter the **ID** of the task you want to delete, for example: `1`.

If found, output will be similar to:

```text
Task removed: Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
```

If not found:

```text
Task with id 10 not found.
```

---

## Limitations and Notes

- All tasks are stored **in memory only**.
  - When you **exit the program**, all tasks are lost.
- There is **no validation** on the `status` string beyond what the user types.
  - It is recommended to use: `TODO`, `IN_PROGRESS`, `DONE`.
- This project is intended for **learning and demonstration** purposes, not production use.

Possible future improvements:

- Add file-based or database **persistence**.
- Use an **enum** for task status instead of free text.
- Add **update/edit** feature for existing tasks.
- Add **input validation** and better error handling.

---

## Learning Objectives

This project is useful if you want to practice:

- Designing simple classes and relationships in Java
- Working with `List` and looping through elements
- Handling user input from the console
- Building a small but complete console application

---

## License

You can treat this project as free to use for **learning, modification, and experimentation**. If you publish or share derived work, a simple note mentioning that you built it from a basic Java console Task Manager example is appreciated but not required.

---

# مدیریت کارها (برنامه کنسولی)

## معرفی (فارسی)

این پروژه یک **مدیر تسک (Task Manager)** ساده و کنسولی است که با زبان **جاوا** نوشته شده است. با استفاده از این برنامه می‌توانید:

- **تسک جدید اضافه کنید** (همراه با عنوان، توضیحات و وضعیت)
- **همه تسک‌ها را ببینید** (لیست همه کارهای ثبت‌شده)
- **یک تسک را بر اساس شناسه (ID) حذف کنید**

هدف اصلی این پروژه، آموزش مفاهیم پایه‌ای زیر است:

- **برنامه‌نویسی شیءگرا (OOP)** در جاوا
- کار با **کلاس‌ها و اشیاء** (`Task`، `TaskManager`، `Main`)
- استفاده از **لیست‌ها و کالکشن‌ها** (`List` و `ArrayList`)
- خواندن ورودی کاربر از **کنسول** با استفاده از `Scanner`

---

## ساختار پروژه

```text
untitled/
├─ src/
│  ├─ Main.java         // نقطه شروع برنامه و نمایش منوی متنی
│  ├─ Task.java         // مدل داده‌ای که یک تسک را نمایش می‌دهد
│  └─ TaskManager.java  // کلاس مدیریت‌کننده لیست تسک‌ها
└─ README.md            // مستندات پروژه
```

- **`Main.java`**
  - شامل متد `main` است.
  - منوی متنی را در کنسول نمایش می‌دهد.
  - ورودی کاربر را می‌خواند و متدهای `TaskManager` را صدا می‌زند.

- **`Task.java`**
  - نماینده‌ی یک **تسک واحد** در سیستم است.
  - فیلدها: `id`، `title`، `description`، `status`.
  - متدهای getter و متد `toString()` برای چاپ مناسب تسک در خروجی را دارد.

- **`TaskManager.java`**
  - یک `List<Task>` و یک متغیر `nextId` نگه می‌دارد.
  - امکان **افزودن**، **نمایش** و **حذف** تسک‌ها را فراهم می‌کند.

---

## پیش‌نیازها

- نصب بودن **JDK 8 یا بالاتر**
- داشتن یک محیط توسعه یا ابزار مناسب جاوا، مانند:
  - IntelliJ IDEA
  - Eclipse
  - VS Code (به همراه افزونه‌های جاوا)

در صورت تنظیم بودن `JAVA_HOME` و `PATH`، می‌توانید پروژه را از طریق خط فرمان نیز اجرا کنید.

---

## نحوه اجرا با IDE

1. پوشه‌ی پروژه (مثلاً `untitled`) را در IDE خود باز کنید.
2. مطمئن شوید که **SDK/JDK پروژه** به درستی تنظیم شده باشد.
3. از داخل پوشه `src` فایل `Main.java` را باز کنید.
4. متد `main` کلاس `Main` را اجرا کنید.
5. منوی زیر در کنسول نمایش داده می‌شود:

   ```text
   ==== Task Manager ====
   1. Add task
   2. Show all tasks
   3. Delete task
   0. Exit
   Choose an option:
   ```

6. شماره گزینه مورد نظر را وارد کرده و کلید **Enter** را بزنید.

---

## نحوه اجرا با خط فرمان (Command Line)

از ریشه پروژه (`untitled/`) می‌توانید با استفاده از دستورات زیر برنامه را کامپایل و اجرا کنید (نمونه برای ویندوز):

```bash
# کامپایل
javac -d out src\Task.java src\TaskManager.java src\Main.java

# اجرا
cd out
java Main
```

> نکته: این دستورات را می‌توانید در **Command Prompt** یا **PowerShell** اجرا کنید. در صورت وجود فاصله در مسیر، لازم است از کوتیشن (`"`) استفاده کنید.

---

## مثال‌های استفاده

### ۱. اضافه کردن تسک جدید

- گزینه `1` را از منو انتخاب کنید.
- یک **عنوان** وارد کنید، مثل: `Study Java`.
- یک **توضیح** وارد کنید، مثل: `Read OOP chapter`.
- یک **وضعیت** وارد کنید، مثل: `TODO`.

برنامه پیغامی شبیه زیر نمایش می‌دهد:

```text
Task added: Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
```

### ۲. نمایش همه تسک‌ها

- گزینه `2` را انتخاب کنید.
- همه تسک‌های ذخیره‌شده در حافظه نمایش داده می‌شوند، مثل:

```text
Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
Task{id=2, title='Gym', description='Leg day workout', status='IN_PROGRESS'}
```

### ۳. حذف یک تسک

- گزینه `3` را انتخاب کنید.
- شناسه‌ی (ID) تسکی که می‌خواهید حذف کنید را وارد کنید، مثلاً: `1`.

اگر تسک پیدا شود، خروجی شبیه زیر خواهد بود:

```text
Task removed: Task{id=1, title='Study Java', description='Read OOP chapter', status='TODO'}
```

اگر تسکی با آن شناسه موجود نباشد:

```text
Task with id 10 not found.
```

---

## محدودیت‌ها و نکات

- همه تسک‌ها فقط در **حافظه (RAM)** نگه‌داری می‌شوند.
  - با بستن برنامه، تمام تسک‌ها از بین می‌روند.
- روی مقدار `status` چک سخت‌گیرانه‌ای انجام نمی‌شود.
  - پیشنهاد می‌شود از مقادیر `TODO`، `IN_PROGRESS` و `DONE` استفاده کنید.
- این پروژه بیشتر برای **یادگیری و تمرین** طراحی شده و برای استفاده در محیط واقعی تولیدی (Production) در نظر گرفته نشده است.

ایده‌هایی برای توسعه در آینده:

- اضافه کردن **ذخیره‌سازی در فایل یا دیتابیس**.
- استفاده از **enum** برای وضعیت تسک به جای رشته آزاد.
- اضافه کردن امکان **ویرایش/به‌روزرسانی** تسک‌ها.
- افزودن **اعتبارسنجی ورودی‌ها** و مدیریت خطای قوی‌تر.

---

## اهداف آموزشی

با کار کردن روی این پروژه می‌توانید مهارت‌های زیر را تمرین کنید:

- طراحی کلاس‌ها و روابط ساده در جاوا
- کار با `List` و پیمایش روی عناصر با حلقه‌ها
- مدیریت ورودی کاربر از طریق کنسول
- ساخت یک برنامه‌ی کوچک و کامل کنسولی از صفر تا اجرا

---

## مجوز استفاده

می‌توانید از این پروژه برای **یادگیری، تغییر، توسعه و آزمایش** آزادانه استفاده کنید. در صورت انتشار یا اشتراک‌گذاری نسخه‌های توسعه‌یافته، بد نیست اشاره‌ای کوچک کنید که این کار بر پایه یک مثال ساده مدیر تسک کنسولی در جاوا ساخته شده است، اما الزامی نیست.
