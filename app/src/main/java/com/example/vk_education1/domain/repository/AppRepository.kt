package com.example.vk_education1.domain.repository

import com.example.vk_education1.domain.model.AppInfo
import kotlinx.coroutines.flow.Flow

interface AppRepository {
    suspend fun getApps(): List<AppInfo>
    suspend fun getRating(id: String): Float
    suspend fun loadRatingsSequentially(ids: List<String>): Map<String, Float>
    suspend fun loadRatingsInParallel(ids: List<String>): Map<String, Float>


    fun observeAppDetails(id: String): Flow<AppInfo>


    suspend fun toggleWishlist(id: String)


    suspend fun refreshAppDetails(id: String)
}