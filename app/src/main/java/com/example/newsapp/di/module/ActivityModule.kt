package com.example.newsapp.di.module

import android.app.Activity
import android.content.Context
import com.example.newsapp.di.ActivityContext
import com.example.newsapp.di.ActivityScope
import dagger.Module
import dagger.Provides

@Module
class ActivityModule( private val activity: Activity) {

    @ActivityContext
    @Provides
    fun provideContext(): Context {
        return activity
    }
}