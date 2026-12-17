import java.net.URL
import java.security.MessageDigest

plugins {
    id("com.android.application")
    id("kotlin-android")
    id("com.google.gms.google-services")
    id("com.google.firebase.crashlytics")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.sila.app.sila_app"
    compileSdk = 35
    ndkVersion = "27.0.12077973"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.sila.app.sila_app"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = 24
        targetSdk = 35
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // TODO: Add your own signing config for the release build.
            // Signing with the debug keys for now, so `flutter run --release` works.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
}

// google-services.json is gitignored in the current tree. Restore the exact
// historical copy already present in this public repository when CI builds
// without a local file, and verify it before the Google Services plugin runs.
val googleServicesFile = layout.projectDirectory.file("google-services.json").asFile
val restoreGoogleServices by tasks.registering {
    onlyIf { !googleServicesFile.exists() }
    doLast {
        val source = URL(
            "https://raw.githubusercontent.com/7amed3li/Sila/" +
                "458d172a43d08f66b92713f060ecc9efb1245648/" +
                "sila_app/android/app/google-services.json"
        )
        val bytes = source.openStream().use { it.readBytes() }
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(bytes)
            .joinToString("") { "%02x".format(it) }
        check(digest == "ba759e040f922cbf3365840e4da9831ac0e04366027d9890bc16d8b757aa0598") {
            "Historical google-services.json checksum mismatch"
        }
        googleServicesFile.writeBytes(bytes)
    }
}

tasks.matching {
    it.name.startsWith("process") && it.name.endsWith("GoogleServices")
}.configureEach {
    dependsOn(restoreGoogleServices)
}

tasks.named("preBuild") {
    dependsOn(restoreGoogleServices)
}
