package com.android.testlibaarsample

import android.app.Application
import com.cardinalhealth.vantus.shared.config.Environment
import com.cardinalhealth.vantus.shared.config.SDKInitializer

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()

        SDKInitializer.init(
            environment = Environment.DEV, headers = emptyMap(), // no auth needed
            platformModule = com.cardinalhealth.vantus.shared.di.androidModule
        )
    }
}