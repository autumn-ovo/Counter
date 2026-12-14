plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.counterv2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.counterv2"
        minSdk = 34
        targetSdk = 34
        versionCode = 2
        versionName = "2.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
