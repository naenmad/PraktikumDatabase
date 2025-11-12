# 🎨 STYLE GUIDE - Task Manager Application

Panduan style untuk konsistensi tampilan aplikasi Task Manager.

---

## 🎨 COLOR PALETTE

### Primary Colors
```
Brand Green:     #4C8F5A  (rgb: 76, 143, 90)   - Logo, judul, tombol utama
Background:      #F5F5F5  (rgb: 245, 245, 245) - Panel background
White:           #FFFFFF  (rgb: 255, 255, 255) - Main background
Border:          #CCCCCC  (rgb: 204, 204, 204) - Border input/panel
Text Dark:       #333333  (rgb: 51, 51, 51)    - Text utama
```

### Button Colors
```
Success:   #4C8F5A  (rgb: 76, 143, 90)   - SAVE, ADD, LOGIN
Danger:    #DC3333  (rgb: 220, 51, 51)   - DELETE
Warning:   #FF9999  (rgb: 255, 153, 153) - EDIT
Neutral:   #666666  (rgb: 102, 102, 102) - CANCEL, LOGOUT
```

---

## 📝 TYPOGRAPHY

### Font Family
```
Primary: Segoe UI
Fallback: Arial, sans-serif
```

### Font Sizes & Weights
```
Page Title:     18pt, Bold     - Judul form utama
Section Title:  14pt, Bold     - Judul section
Label:          13pt, Bold     - Label form
Input/Text:     13pt, Regular  - Input field, body text
Button:         13pt, Bold     - Tombol
Table:          12pt, Regular  - Isi tabel
```

---

## 📐 SPACING & SIZING

### Panel/Container
```
Padding (Horizontal): 40px (kiri & kanan)
Padding (Vertical):   30px (atas & bawah)
Border Width:         1px
Border Radius:        0px (sharp corners)
```

### Components
```
Input Height:         40px
Button Height:        40px
ComboBox Height:      40px
TextArea Height:      100px
```

### Spacing Between Components
```
After Title:          20px
Between Inputs:       18px
Before Buttons:       35px
Button Spacing:       (auto/max space)
```

---

## 🔲 COMPONENT STYLES

### Text Field
```
Font: Segoe UI, 13pt
Height: 40px
Border: 1px solid #CCCCCC
Padding: 5px 10px
Background: #FFFFFF
```

### Text Area
```
Font: Segoe UI, 13pt
Height: 100px
Border: 1px solid #CCCCCC
Padding: 5px 10px
Background: #FFFFFF
Line Wrap: true
Word Wrap: true
```

### Button (Primary - Green)
```
Background: #4C8F5A
Foreground: #FFFFFF
Font: Segoe UI, 13pt, Bold
Height: 40px
Width: 120px
Cursor: Hand
```

### Button (Danger - Red)
```
Background: #DC3333
Foreground: #FFFFFF
Font: Segoe UI, 13pt, Bold
Height: 40px (Dashboard: 35px)
Width: 110-120px
Cursor: Hand
```

### Button (Warning - Orange)
```
Background: #FF9999
Foreground: #FFFFFF
Font: Segoe UI, 13pt, Bold
Height: 35px
Width: 105px
Cursor: Hand
```

### Button (Neutral - Gray)
```
Background: #666666
Foreground: #FFFFFF
Font: Segoe UI, 13pt, Bold
Height: 35-40px
Width: 100-120px
Cursor: Hand
```

### Label
```
Font: Segoe UI, 13pt, Bold
Foreground: #333333
Add asterisk (*) for required fields
```

### ComboBox
```
Font: Segoe UI, 13pt
Height: 40px
Background: #FFFFFF
```

### Table
```
Font: Segoe UI, 12pt
Header Font: Bold
Row Height: auto
Selection Background: #4C8F5A (light)
Grid Color: #CCCCCC
```

---

## 🎯 FORM LAYOUTS

### Login Form
```
Width: 404px
Panel Background: #FFFFFF
Title: "TASK MANAGER" - 28pt, Bold, #4C8F5A
Input Width: 364px
Button Width: 364px (full width)
Padding: 20px
```

### Dashboard Form
```
Min Width: 400px
Panel Background: #FFFFFF
Title: 20pt, Bold, #4C8F5A
Table: Full width with scroll
Buttons: Fixed width (105-120px)
```

### Task Dialog
```
Width: 460px
Panel Background: #F5F5F5
Border: 1px solid #CCCCCC
Title: 18pt, Bold, #4C8F5A
Separator: Below title
Modal: true
Resizable: false
Input Width: 380px
```

---

## ✅ CONSISTENCY CHECKLIST

Setiap form harus memiliki:

- [ ] Color scheme yang sama (green: #4C8F5A)
- [ ] Font Segoe UI di semua text
- [ ] Border #CCCCCC untuk input
- [ ] Button dengan warna sesuai fungsi
- [ ] Spacing konsisten (18px antar komponen)
- [ ] Height button 35-40px
- [ ] Label dengan bold font
- [ ] Required field dengan asterisk (*)
- [ ] Cursor hand untuk semua button
- [ ] Background panel sesuai (white/light gray)

---

## 🎨 ICON & VISUAL ELEMENTS

### Required Field Indicator
```
Symbol: *
Color: #DC3333 (red) atau black
Position: Setelah label
```

### Separator Line
```
Height: 1-2px
Color: #CCCCCC
Margin: 6-10px vertical
```

### Border
```
All Inputs: 1px solid #CCCCCC
Panels: 1px solid #CCCCCC (optional)
```

---

## 📱 RESPONSIVE BEHAVIOR

### Minimum Sizes
```
Login Form: 404px width
Dashboard: 400px min width
Task Dialog: 460px width
```

### Maximum Sizes
```
All forms: Auto/default (tidak set max)
```

---

## 🔄 STATES

### Button States
```
Normal: Background sesuai type
Hover: Slightly darker (handled by LAF)
Pressed: Darker (handled by LAF)
Disabled: Gray out
```

### Input States
```
Normal: White background, gray border
Focus: Keep border, no special highlight
Error: Trigger via validation message
```

---

## 💬 MESSAGES

### Success Message
```
Type: JOptionPane.INFORMATION_MESSAGE
Icon: Info icon
Title: "Sukses"
```

### Error Message
```
Type: JOptionPane.ERROR_MESSAGE
Icon: Error icon
Title: "Error"
```

### Warning/Validation
```
Type: JOptionPane.WARNING_MESSAGE
Icon: Warning icon
Title: "Validasi" atau "Peringatan"
```

### Confirmation
```
Type: JOptionPane.YES_NO_OPTION
Title: "Konfirmasi"
```

---

## 📋 FORM VALIDATION

### Required Fields
```
- Mark dengan asterisk (*)
- Show warning jika kosong
- Focus ke field yang error
```

### Date Format
```
Format: yyyy-MM-dd
Example: 2025-12-31
Validation: ParseException handling
```

---

**Style guide ini memastikan konsistensi visual di seluruh aplikasi Task Manager!** 🎨
