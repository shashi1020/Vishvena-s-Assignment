package com.ai.neurallens.di

import com.ai.neurallens.domain.FaceDetectionManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    fun provideFaceDetectionManager(): FaceDetectionManager {
        return FaceDetectionManager()
    }
}