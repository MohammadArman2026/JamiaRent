package com.example.jamiarent.di

import com.example.auth.data.repository.GoogleSigninImpl
import com.example.auth.domain.GoogleSignIn
import com.example.property.data.repository.PropertyRepositoryImpl
import com.example.property.domain.repository.PropertyRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


//binding repository with interface
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPropertyRepository(
        impl: PropertyRepositoryImpl
    ): PropertyRepository

    @Binds
    @Singleton
    abstract fun bindGoogleRepository(
        impl: GoogleSigninImpl
    ): GoogleSignIn
}