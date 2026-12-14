package com.example.wallet.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wallet-face-login", "engine ready=$ok ($message)") }
    }
}
