
package com.livetranslate.pro.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TranslationDao {
    @Insert suspend fun insert(item: TranslationEntity)
    @Query("SELECT * FROM TranslationEntity") fun getAll(): Flow<List<TranslationEntity>>
}
