package com.example.vk_education1.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.vk_education1.data.local.dao.AppDetailsDao
import com.example.vk_education1.data.local.entity.AppDetailsEntity

@Database(
    entities = [AppDetailsEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDetailsDao(): AppDetailsDao
}