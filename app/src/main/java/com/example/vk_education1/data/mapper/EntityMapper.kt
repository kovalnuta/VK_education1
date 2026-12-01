package com.example.vk_education1.data.mapper

import com.example.vk_education1.data.local.entity.AppDetailsEntity
import com.example.vk_education1.domain.model.AppInfo

fun AppDetailsEntity.toDomain(): AppInfo = AppInfo(
    id = id,
    name = name,
    description = description,
    category = category,
    iconUrl = iconUrl,
    isInWishlist = isInWishlist
)

fun AppInfo.toEntity(): AppDetailsEntity = AppDetailsEntity(
    id = id,
    name = name,
    description = description,
    category = category,
    iconUrl = iconUrl,
    isInWishlist = isInWishlist
)