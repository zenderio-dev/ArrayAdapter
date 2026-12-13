plugins {
    id("com.android.application") version "9.4.1"
}

android {
    namespace = "com.example.arrayadapter"
    compileSdk {
        version = release(37)
    }
    defaultConfig {
        applicationId = "com.example.arrayadapter"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
}
