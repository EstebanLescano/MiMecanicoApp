plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.eal.mimecanico"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.eal.mimecanico"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    // Retrofit y Gson
    implementation(libs.retrofit)
    implementation(libs.converter.gson)

    // OkHttp Logging (para ver las peticiones en el logcat)
    implementation(libs.logging.interceptor)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}