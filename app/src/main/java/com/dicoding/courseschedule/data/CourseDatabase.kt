package com.dicoding.courseschedule.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.dicoding.courseschedule.util.DB_NAME
import com.dicoding.courseschedule.util.ONE

//TODO 3 : Define room database class
@Database(entities = [Course::class], version = ONE, exportSchema = false)
abstract class CourseDatabase : RoomDatabase() {

    abstract fun courseDao(): CourseDao

    companion object {

        @Volatile
        private var instance: CourseDatabase? = null

        fun getInstance(context: Context): CourseDatabase = synchronized(this) {
            instance ?: Room.databaseBuilder(
                context, CourseDatabase::class.java, DB_NAME
            ).build()
        }
    }
}
