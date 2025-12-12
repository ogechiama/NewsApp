package com.example.newsapp.di.component

import com.example.newsapp.MyApplication
import com.example.newsapp.di.module.ApplicationModule
import dagger.Component
import javax.inject.Singleton

@Component(modules=[ApplicationModule::class])
@Singleton
interface ApplicationComponent{

    fun inject(application: MyApplication)
}