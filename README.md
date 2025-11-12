# 📋 Task Manager - Aplikasi Manajemen Tugas

Aplikasi desktop berbasis Java Swing untuk mengelola tugas/task harian dengan fitur CRUD lengkap dan autentikasi user.

## ✨ Fitur Utama

- **Login System** - Autentikasi user dengan username dan password
- **Dashboard Interaktif** - Tampilan dashboard dengan daftar tugas
- **CRUD Task** - Create, Read, Update, Delete tugas
- **Task Management** - Kelola judul, deskripsi, deadline, dan status tugas
- **User-specific Tasks** - Setiap user hanya melihat tugas miliknya sendiri
- **Professional UI** - Tampilan modern dan user-friendly

## 🛠️ Teknologi

- **Java SE** - Bahasa pemrograman utama
- **Swing/AWT** - GUI framework
- **MySQL** - Database management
- **JDBC** - Database connectivity
- **NetBeans** - IDE development
- **JCalendar** - Date picker component

## 📁 Struktur Project

```
PraktikumDatabase/
├── src/
│   ├── dao/
│   │   ├── UserDAO.java      # Data Access Object untuk User
│   │   └── TaskDAO.java      # Data Access Object untuk Task
│   ├── model/
│   │   ├── User.java         # Model User
│   │   └── Task.java         # Model Task
│   ├── util/
│   │   └── DatabaseConnection.java  # Koneksi database
│   ├── view/
│   │   ├── LoginForm.java/.form     # Form Login
│   │   ├── DashboardForm.java/.form # Dashboard utama
│   │   └── TaskDialog.java/.form    # Dialog input/edit task
│   └── main/
│       └── main.java         # Entry point aplikasi
├── database.sql              # Script database
└── README.md                 # Dokumentasi
```

## 🚀 Cara Instalasi

### 1. Persiapan Database

```sql
-- Jalankan script database.sql di MySQL
mysql -u root -p < database.sql
```

Atau import manual:
1. Buka MySQL Workbench / phpMyAdmin
2. Buat database `praktikum_database`
3. Jalankan script `database.sql`

### 2. Konfigurasi Koneksi Database

Edit file `src/util/DatabaseConnection.java`:

```java
String url = "jdbc:mysql://localhost:3306/praktikum_database";
String user = "root";
String pass = ""; // Sesuaikan dengan password MySQL Anda
```

### 3. Install Library Dependencies

Download dan tambahkan ke Project Libraries:
- **MySQL Connector/J** (JDBC Driver)
  - Download: https://dev.mysql.com/downloads/connector/j/
- **JCalendar** (Date Picker)
  - Download: https://toedter.com/jcalendar/

Di NetBeans:
1. Right-click project → Properties
2. Libraries → Add JAR/Folder
3. Tambahkan `mysql-connector-java-x.x.xx.jar` dan `jcalendar-x.x.x.jar`

### 4. Compile & Run

```bash
# Via NetBeans
F6 atau Run → Run Project

# Via Command Line
cd src
javac -cp ".;../lib/*" main/main.java
java -cp ".;../lib/*" main.main
```

## 👤 Default Login Credentials

| Username | Password    | Role  | Fullname      |
|----------|-------------|-------|---------------|
| admin    | admin123    | admin | Administrator |
| user1    | password123 | user  | John Doe      |
| user2    | password123 | user  | Jane Smith    |

## 📊 Database Schema

### Tabel: `users`
```sql
- id (INT, PRIMARY KEY, AUTO_INCREMENT)
- username (VARCHAR(50), UNIQUE)
- password (VARCHAR(255))
- fullname (VARCHAR(100))
- role (VARCHAR(20))
- created_at (TIMESTAMP)
```

### Tabel: `tasks`
```sql
- id (INT, PRIMARY KEY, AUTO_INCREMENT)
- title (VARCHAR(200))
- description (TEXT)
- deadline (DATE)
- status (VARCHAR(20)) -- 'Pending' atau 'Done'
- user_id (INT, FOREIGN KEY)
- created_at (TIMESTAMP)
- updated_at (TIMESTAMP)
```

## 🎨 Tampilan Aplikasi

### Login Form
- Input username dan password
- Validasi credentials
- Navigasi ke dashboard setelah login berhasil

### Dashboard
- Welcome message dengan nama user
- Tabel daftar tugas (Judul, Deskripsi, Deadline, Status)
- Tombol: **ADD TASK**, **EDIT**, **DELETE**, **LOGOUT**

### Task Dialog
- Form input/edit task
- Field: Judul, Deskripsi, Deadline (DatePicker), Status (ComboBox)
- Validasi input
- Tombol: **SAVE**, **CANCEL**

## 🔧 Cara Penggunaan

1. **Login** - Masukkan username dan password, klik LOGIN
2. **Lihat Tasks** - Dashboard menampilkan semua task Anda
3. **Tambah Task** - Klik ADD TASK → Isi form → SAVE
4. **Edit Task** - Pilih task di tabel → Klik EDIT → Ubah data → SAVE
5. **Hapus Task** - Pilih task di tabel → Klik DELETE → Konfirmasi
6. **Logout** - Klik LOGOUT untuk kembali ke halaman login

## 🎯 Fitur Tambahan

- **Auto-refresh** tabel setelah Add/Edit/Delete
- **Confirmation dialog** saat delete task
- **Input validation** pada semua form
- **Error handling** untuk database operations
- **Column auto-sizing** pada tabel
- **Hidden ID column** untuk keamanan

## ⚠️ Troubleshooting

### Error: ClassNotFoundException: com.mysql.cj.jdbc.Driver
**Solusi**: Tambahkan MySQL Connector JAR ke project libraries

### Error: Access denied for user 'root'@'localhost'
**Solusi**: Periksa username/password di `DatabaseConnection.java`

### Error: Cannot find symbol JDateChooser
**Solusi**: Tambahkan JCalendar library ke project

### Form tidak muncul di NetBeans
**Solusi**: 
1. Buka file .form di NetBeans
2. Switch ke Design view
3. Clean & Build project

## 📝 Notes

- Password di database disimpan dalam **plain text** (untuk demo)
- Untuk production, gunakan **password hashing** (BCrypt, etc.)
- Status task hanya 2 pilihan: **Pending** atau **Done**
- Setiap user hanya bisa melihat dan manage task miliknya sendiri

## 👨‍💻 Developer

**Praktikum Database**  
Asisten Laboratorium

## 📄 License

Project ini dibuat untuk keperluan pembelajaran praktikum database.

---

**Happy Coding! 🚀**
