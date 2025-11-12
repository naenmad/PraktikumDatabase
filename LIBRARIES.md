# 📚 Library Dependencies & Download Links

Project ini membutuhkan 1 library eksternal yang harus ditambahkan ke project.

## 📥 Download Library

### 1. MySQL Connector/J (JDBC Driver) ✅ **WAJIB**

**Fungsi**: Driver JDBC untuk koneksi ke database MySQL

**Download Link**:
- **Direct Download**: https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.2.0/mysql-connector-j-8.2.0.jar
- **Official**: https://dev.mysql.com/downloads/connector/j/
- **Maven Central**: https://search.maven.org/artifact/com.mysql/mysql-connector-j

**File**: `mysql-connector-j-8.2.0.jar`

**Cara Install**:
1. Download file JAR dari link di atas
2. Copy file `.jar` ke folder `lib/` dalam project ini
3. Di NetBeans:
   - Right-click project → Properties
   - Libraries → Compile → Add JAR/Folder
   - Pilih file `mysql-connector-j-8.2.0.jar`
   - OK

---

## ⚠️ CATATAN PENTING

### **JCalendar TIDAK DIPERLUKAN LAGI** ✅

Project ini sudah diupdate untuk **TIDAK menggunakan JCalendar**. 
Input tanggal sekarang menggunakan **JTextField** dengan format `yyyy-MM-dd`.

**Keuntungan**:
- ✅ Tidak perlu download library tambahan
- ✅ Lebih ringan dan cepat
- ✅ Mudah digunakan (tinggal ketik tanggal)
- ✅ Format standar ISO (yyyy-MM-dd)

**Contoh input tanggal**: `2025-12-31`

---

## 📂 Struktur Folder Library

```
PraktikumDatabase/
├── lib/
│   └── mysql-connector-j-8.2.0.jar  ← Simpan di sini
├── src/
└── README.md
```

---

## 🚀 Quick Setup

### Windows (PowerShell):
```powershell
# Download MySQL Connector
Invoke-WebRequest -Uri "https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.2.0/mysql-connector-j-8.2.0.jar" -OutFile "lib/mysql-connector-j-8.2.0.jar"
```

### Linux/Mac:
```bash
# Download MySQL Connector
cd lib
wget https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.2.0/mysql-connector-j-8.2.0.jar
```

---

## ✅ Verifikasi

Setelah install, cek di NetBeans:
1. Right-click project → Properties
2. Libraries → Compile
3. Pastikan ada: `mysql-connector-j-8.2.0.jar`

---

**Selamat menggunakan Task Manager! 🚀**
