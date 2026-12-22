plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.jahirtrap.composefastscroll.sample"
    compileSdk = 37
    compileSdkMinor = 1

    defaultConfig {
        applicationId = "com.jahirtrap.composefastscroll.sample"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = version.toString()
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":composefastscroll"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
}
