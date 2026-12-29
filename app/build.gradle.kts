plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.pycompany.skycastweather"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.pycompany.skycastweather"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

// Retrofit - API communication
    implementation("com.squareup.retrofit2:retrofit:2.11.0")

// GSON - JSON conversion
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

// OkHttp - Network logging
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

// Kotlin Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}