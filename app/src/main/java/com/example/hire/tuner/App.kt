package com.example.hire.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("id-photo-score-tuning", "engine ready=$ok ($message)") }
    }
}
