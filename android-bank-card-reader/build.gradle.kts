plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    alias(libs.plugins.vanniktech.maven.publish)
}

android {
    namespace = "com.emvreader.nfc"
    compileSdk = 36

    defaultConfig {
        minSdk = 21
        
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
    
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.1")
    
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
}

// Publishing: Maven Central (io.github.arm63) and JitPack (com.github.Arm63).
// Release builds: tag push -> .github/workflows/release.yml -> publishToMavenCentral.
mavenPublishing {
    // Uploads a deployment to the Central Portal; it is released by clicking "Publish"
    // at central.sonatype.com (Central releases are permanent, so keep the manual gate).
    publishToMavenCentral()

    // Sign only when a key is configured (release workflow / local release).
    // JitPack and plain publishToMavenLocal builds stay unsigned.
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }

    // JitPack serves the build under com.github.<user>; keep that group there.
    val onJitPack = System.getenv("JITPACK") == "true"
    coordinates(
        groupId = if (onJitPack) "com.github.Arm63" else "io.github.arm63",
        artifactId = "android-emv-nfc-card-reader",
        version = "1.2.2"
    )

    pom {
        name.set("Android EMV NFC Card Reader")
        description.set(
            "Android NFC credit/debit card reader library in Kotlin: read EMV card number, expiry and " +
                "cardholder name from contactless cards; detect Apple Pay, Google Wallet and Samsung Pay."
        )
        inceptionYear.set("2025")
        url.set("https://github.com/Arm63/android-emv-nfc-card-reader")

        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
                distribution.set("repo")
            }
        }

        developers {
            developer {
                id.set("Arm63")
                name.set("Armen Asatryan")
                url.set("https://github.com/Arm63")
            }
        }

        scm {
            url.set("https://github.com/Arm63/android-emv-nfc-card-reader")
            connection.set("scm:git:https://github.com/Arm63/android-emv-nfc-card-reader.git")
            developerConnection.set("scm:git:ssh://git@github.com/Arm63/android-emv-nfc-card-reader.git")
        }
    }
}

