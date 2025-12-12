package com.example.newsapp.di.module

import android.content.Context
import com.example.newsapp.MyApplication
import com.example.newsapp.di.ApplicationContext
import dagger.Module
import dagger.Provides


@Module
class ApplicationModule(private val application: MyApplication){

    @ApplicationContext
    @Provides
    fun provideContext(): Context {
        return application

    }

}