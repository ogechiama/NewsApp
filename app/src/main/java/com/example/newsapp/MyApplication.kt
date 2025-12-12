package com.example.newsapp

import android.app.Application
import com.example.newsapp.di.component.ApplicationComponent
import com.example.newsapp.di.component.DaggerApplicationComponent
import com.example.newsapp.di.module.ApplicationModule

class MyApplication : Application() {

    private lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()
        getDependencies()
    }

    private fun getDependencies(){
        applicationComponent = DaggerApplicationComponent.builder()
            .applicationModule(ApplicationModule(this)).build()
        applicationComponent.inject(this)


    }
}