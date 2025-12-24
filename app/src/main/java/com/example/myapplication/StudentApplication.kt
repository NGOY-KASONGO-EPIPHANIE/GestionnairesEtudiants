package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.StudentDatabase
import com.example.myapplication.data.StudentRepository

class StudentApplication : Application() {
    val database by lazy { StudentDatabase.getDatabase(this) }
    val repository by lazy { StudentRepository(database.studentDao()) }
}
