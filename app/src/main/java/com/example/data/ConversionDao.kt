package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversionDao {
    @Query("SELECT * FROM conversions ORDER BY timestamp DESC")
    fun getAllConversions(): Flow<List<ConversionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversion(conversion: ConversionEntity): Long

    @Update
    suspend fun updateConversion(conversion: ConversionEntity)

    @Delete
    suspend fun deleteConversion(conversion: ConversionEntity)

    @Query("DELETE FROM conversions")
    suspend fun clearHistory()
}
