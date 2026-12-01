package com.example.vk_education1.di

import android.content.Context
import androidx.room.Room
import com.example.vk_education1.data.local.AppDatabase
import com.example.vk_education1.data.local.dao.AppDetailsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "app_database")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideAppDetailsDao(db: AppDatabase): AppDetailsDao = db.appDetailsDao()
}