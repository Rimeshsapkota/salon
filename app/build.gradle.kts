plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.salon"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.salon"
        minSdk = 31
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}


dependencies {

    // Android Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)

    // Material Design
    implementation(libs.material)


    // Jetpack Compose
    implementation(platform("androidx.compose:compose-bom:2025.05.00"))

    implementation("androidx.activity:activity-compose:1.10.1")

    implementation("androidx.compose.ui:ui")

    implementation("androidx.compose.ui:ui-tooling-preview")

    implementation("androidx.compose.material3:material3")

    debugImplementation(
        "androidx.compose.ui:ui-tooling"
    )


    // Navigation
    implementation(
        "androidx.navigation:navigation-compose:2.9.0"
    )


    // ViewModel Compose
    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.9.0"
    )


    // Testing
    testImplementation(libs.junit)

    androidTestImplementation(
        libs.androidx.junit
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )
}