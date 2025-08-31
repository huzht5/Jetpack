package com.hzt.jetpack.hilt

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AnalyticsModule {
    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class AnalyticsImpl

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class RetrofitImpl

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class AuthImpl

    @Qualifier
    @Retention(AnnotationRetention.BINARY)
    annotation class OtherImpl

    @AnalyticsImpl
    @Singleton
    @Binds
    abstract fun bindAnalyticsService(
        analyticsServiceImpl: AnalyticsServiceImpl
    ): AnalyticsService

    companion object {
        @RetrofitImpl
        @Provides
        fun provideRetrofitService() : AnalyticsService {
            return RetrofitServiceImpl()
        }

        @AuthImpl
        @Provides
        fun provideAuthService() : AnalyticsService {
            return AuthServiceImpl()
        }

        @OtherImpl
        @Provides
        fun provideOtherService() : AnalyticsService {
            return OtherServiceImpl()
        }
    }
}