package com.example.kostfinder

import android.app.Application
import com.cloudinary.android.MediaManager

class KostFinderApp : Application() {
    override fun onCreate() {
        super.onCreate()

        // Read Cloudinary configuration from local.properties via BuildConfig
        val config = mutableMapOf<String, String>()
        if (BuildConfig.CLOUDINARY_CLOUD_NAME.isNotBlank()) {
            config["cloud_name"] = BuildConfig.CLOUDINARY_CLOUD_NAME
            config["api_key"] = BuildConfig.CLOUDINARY_API_KEY
            config["api_secret"] = BuildConfig.CLOUDINARY_API_SECRET
            MediaManager.init(this, config)
        }
    }
}