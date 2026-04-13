
package com.livetranslate.pro.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class TranslationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val original: String,
    val translated: String,
    val time: Long
)
