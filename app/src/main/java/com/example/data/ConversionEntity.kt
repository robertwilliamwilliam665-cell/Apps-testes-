package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversions")
data class ConversionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val fileName: String,
    val fileSize: String,
    val duration: String,
    val status: String, // "PENDING", "PROCESSING", "COMPLETED", "FAILED"
    val outputPath: String,
    val channelMode: String, // "MONO", "STEREO"
    val bitrate: String, // "128 kbps", "192 kbps", "320 kbps"
    val timestamp: Long = System.currentTimeMillis(),
    val conversionSpeed: String, // e.g., "120x (Ultra Speed)"
    val processingTimeMs: Long = 0L
)
