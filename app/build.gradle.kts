import java.io.FileInputStream
import java.util.Properties

plugins {
    id("com.android.application")
}

android {
    namespace = "org.janb.shoppinglist"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }
    buildToolsVersion = "37.0.0"

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }

    defaultConfig {
        applicationId = "org.janb.shoppinglist"
        minSdk = 21
        targetSdk = 37
        versionCode = 6
        versionName = "1.5"
    }

    // Release signing: ANDROID_KEYSTORE is the keystore file, ANDROID_KEYPROPS a
    // properties file with storePassword, keyAlias and keyPassword (see Makefile).
    val keyStore = System.getenv("ANDROID_KEYSTORE")
    val keyProps = System.getenv("ANDROID_KEYPROPS")
    signingConfigs {
        if (!keyStore.isNullOrEmpty() && !keyProps.isNullOrEmpty()) {
            create("release") {
                val kp = Properties().apply { FileInputStream(keyProps).use { load(it) } }
                storeFile = file(keyStore)
                storePassword = kp.getProperty("storePassword")
                keyAlias = kp.getProperty("keyAlias")
                keyPassword = kp.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfigs.findByName("release")?.let { signingConfig = it }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
    implementation("com.mikepenz:materialdrawer:5.0.6@aar") { isTransitive = true }
    implementation("com.android.support:appcompat-v7:23.4.0")
    implementation("com.android.support:support-v4:23.4.0")
    implementation("com.afollestad.material-dialogs:core:0.8.6.0@aar") { isTransitive = true }
    implementation("com.getbase:floatingactionbutton:1.10.0")
    implementation("com.android.support:design:23.4.0")
    implementation("com.mikepenz:aboutlibraries:5.5.7@aar") { isTransitive = true }
    implementation("com.google.code.gson:gson:2.3.1")
    implementation("com.github.ge0rg:MemorizingTrustManager:9e30ffdf7d")
}
