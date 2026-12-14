package com.example.dorm.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("late-night-tuning", "engine ready=$ok ($message)") }
    }
}
