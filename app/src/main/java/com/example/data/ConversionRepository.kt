package com.example.data

import kotlinx.coroutines.flow.Flow

class ConversionRepository(private val conversionDao: ConversionDao) {
    val allConversions: Flow<List<ConversionEntity>> = conversionDao.getAllConversions()

    suspend fun insert(conversion: ConversionEntity): Long {
        return conversionDao.insertConversion(conversion)
    }

    suspend fun update(conversion: ConversionEntity) {
        conversionDao.updateConversion(conversion)
    }

    suspend fun delete(conversion: ConversionEntity) {
        conversionDao.deleteConversion(conversion)
    }

    suspend fun clearHistory() {
        conversionDao.clearHistory()
    }
}
