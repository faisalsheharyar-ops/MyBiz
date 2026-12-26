MyBiz Android — Migration Starter (APK abhi nahi hai)
====================================================

ZIP ka audit:
- Asal MyBiz desktop app Python + Tkinter par bana hai.
- Data layer SQLite hai (db.py); desktop UI main.py mein hai.
- Is liye Windows EXE ko seedha Android APK mein convert nahi kiya ja sakta.

Is starter mein kya hai:
- Android Studio / Kotlin project structure.
- Offline, app-private SQLite database aur MyBiz ke core tables ka initial schema.
- MyBiz ke modules ka basic dashboard shell.

Abhi kya NAHI hai:
- Existing desktop screens aur tamam workflows Android par port nahi hue.
- Login/security/recovery flow, rent/booking/expenses/ledger CRUD, receipts/printing,
  photos/CNIC attachments, reports/export, theme settings aur migration/import tests abhi baqi hain.
- APK build ya device testing nahi hui. Is folder ko complete app ya ready APK na samjhein.

Agla kaam:
1. Android Studio mein is folder ko Open karein.
2. Android SDK (API 35) aur Gradle sync hone dein.
3. Features ko module-by-module port karein, har module ke liye CRUD aur calculations test karein.
4. Desktop mybiz.db se import/migration aur backup/restore test karein.
5. Phir Build > Build APK(s) se debug APK build aur real phone par test karein.

Important data note:
Desktop SQLite schema ka Android schema se milna akela kaafi nahi; existing database ke columns,
constraints, settings, password hash aur attached image files ke liye migration tool aur tests chahiye.
