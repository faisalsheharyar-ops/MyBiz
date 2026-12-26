package com.faisal.mybiz

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/** Offline SQLite foundation. Schema is based on MyBiz/db.py; records stay inside app-private storage. */
class MyBizDatabase(context: Context) : SQLiteOpenHelper(context, "mybiz.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""CREATE TABLE shops(id INTEGER PRIMARY KEY AUTOINCREMENT, shop_no TEXT UNIQUE NOT NULL, floor TEXT, tenant_name TEXT, phone TEXT, cnic TEXT, rent REAL DEFAULT 0, deposit REAL DEFAULT 0, start_date TEXT, status TEXT DEFAULT 'Occupied', notes TEXT, tenant_pic TEXT, cnic_front TEXT, cnic_back TEXT, contract TEXT)""")
        db.execSQL("""CREATE TABLE rent_payments(id INTEGER PRIMARY KEY AUTOINCREMENT, shop_id INTEGER NOT NULL REFERENCES shops(id) ON DELETE CASCADE, month TEXT NOT NULL, amount REAL NOT NULL, paid_on TEXT, method TEXT, note TEXT, deduction REAL DEFAULT 0, deduction_note TEXT, expense_id INTEGER)""")
        db.execSQL("""CREATE TABLE bookings(id INTEGER PRIMARY KEY AUTOINCREMENT, client TEXT NOT NULL, phone TEXT, cnic TEXT, event_type TEXT, event_date TEXT NOT NULL, slot TEXT, per_head REAL DEFAULT 0, guests INTEGER DEFAULT 0, total REAL DEFAULT 0, status TEXT DEFAULT 'Confirmed', notes TEXT)""")
        db.execSQL("""CREATE TABLE booking_payments(id INTEGER PRIMARY KEY AUTOINCREMENT, booking_id INTEGER NOT NULL REFERENCES bookings(id) ON DELETE CASCADE, amount REAL NOT NULL, paid_on TEXT, method TEXT, note TEXT, less REAL DEFAULT 0)""")
        db.execSQL("""CREATE TABLE expenses(id INTEGER PRIMARY KEY AUTOINCREMENT, business TEXT NOT NULL, spent_on TEXT, category TEXT, amount REAL NOT NULL, note TEXT, event_id INTEGER, pic TEXT)""")
        db.execSQL("CREATE TABLE partners(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT UNIQUE NOT NULL, relation TEXT, parts REAL DEFAULT 1, notes TEXT)")
        db.execSQL("CREATE TABLE ledger_pool(id INTEGER PRIMARY KEY AUTOINCREMENT, added_on TEXT, source TEXT, amount REAL NOT NULL, note TEXT)")
        db.execSQL("CREATE TABLE ledger_paid(id INTEGER PRIMARY KEY AUTOINCREMENT, partner_id INTEGER NOT NULL REFERENCES partners(id) ON DELETE CASCADE, paid_on TEXT, amount REAL NOT NULL, kind TEXT, note TEXT)")
        db.execSQL("CREATE TABLE auth(k TEXT PRIMARY KEY, v TEXT)")
        db.execSQL("CREATE TABLE settings(k TEXT PRIMARY KEY, v TEXT)")
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) { /* Add versioned migrations here. */ }
}
