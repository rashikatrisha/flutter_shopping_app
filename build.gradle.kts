// =======================================
// ANDROID / build.gradle.kts (TOP LEVEL)
// With Firebase Google Services classpath
// =======================================
// -------- PROJECT LEVEL GRADLE: android/build.gradle.kts --------

// -------- PROJECT LEVEL: android/build.gradle.kts --------

// Correct Kotlin DSL version for android/build.gradle.kts

buildscript {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://storage.googleapis.com/download.flutter.io") }
    }

    dependencies {
        classpath("com.android.tools.build:gradle:8.2.2")
        classpath("com.google.gms:google-services:4.4.2")
    }
}

allprojects {
    repositories {
        google()
        mavenCentral()
        maven {
            val flutterRoot = System.getenv("FLUTTER_ROOT")
                ?: file("../..").absolutePath
            url = uri("$flutterRoot/bin/cache/artifacts/engine/android")
        }
        maven { url = uri("https://storage.googleapis.com/download.flutter.io") }
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
