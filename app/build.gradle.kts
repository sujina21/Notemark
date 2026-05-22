import java.io.FileInputStream
import java.util.Properties
import com.android.build.api.dsl.BuildType

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.twugteam.sujina.notemark"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.twugteam.sujina.notemark"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    val localProperties = Properties()
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        localProperties.load(FileInputStream(localPropertiesFile))
    }
    fun BuildType.applyCommonBuildConfigField(enableMinify: Boolean = false) {
        if (enableMinify) {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"),"proguard-rules.pro")
        }
        buildConfigField("String","API_KEY","\"${localProperties.getProperty("API_KEY")}\"")
    }

    buildTypes {
        debug {
            applyCommonBuildConfigField()
        }

        release {
            applyCommonBuildConfigField(true)
        }

        create("staging") {
            applyCommonBuildConfigField(true)
        }
    }


    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}


room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {

    // default Android
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // test
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // Coil
    implementation(libs.coil.compose)

    // androidx lifecycle compose (viewmodel + runtime)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // Navigation Compose
    implementation(libs.androidx.navigation.compose)

    // Kotlinx-serialization
    implementation(libs.kotlinx.serialization.json)

    // Preference DataStore & Security Crypto
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.androidx.security.crypto.ktx)

    // Splash screen
    implementation(libs.androidx.core.splashscreen)

    // Koin
    implementation(libs.bundles.koin.compose)

    //Adaptive Layout
    implementation(libs.androidx.material3.window.size.class1)


    // Database - Room
    implementation(libs.room.ktx)
    implementation(libs.room.runtime)
    ksp(libs.room.compiler)


    // Allow use of java.time.Instant below API 26
    coreLibraryDesugaring(libs.desugar.jdk.libs)

    // Logging
    implementation(libs.timber)

    // ktor
    implementation(libs.bundles.ktor)


    //WorkManager
    implementation(libs.androidx.work)


    //paging with room
    implementation(libs.androidx.room.paging)

    //Paging 3
    implementation(libs.androidx.paging.runtime)
    implementation(libs.androidx.paging.compose)

}