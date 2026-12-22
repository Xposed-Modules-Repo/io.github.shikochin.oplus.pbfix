plugins {
    id("com.android.application")
}

// 发布签名从命令行读取（避免把密码写进仓库）：
// ./gradlew :app:assembleRelease -PstoreFile=$HOME/shikochin-release.jks \
//     -PstorePassword=*** -PkeyAlias=shikochin -PkeyPassword=***
val releaseStoreFile = providers.gradleProperty("storeFile").orNull
val releaseStorePassword = providers.gradleProperty("storePassword").orNull
val releaseKeyAlias = providers.gradleProperty("keyAlias").orNull
val releaseKeyPassword = providers.gradleProperty("keyPassword").orNull

android {
    namespace = "io.github.shikochin.oplus.pbfix"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.shikochin.oplus.pbfix"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        if (releaseStoreFile != null) {
            create("shikochin") {
                storeFile = file(releaseStoreFile)
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
            }
        }
    }

    buildTypes {
        release {
            // Keep the API 102 entry class discoverable.
            isMinifyEnabled = false
            signingConfig = signingConfigs.findByName("shikochin") ?: signingConfigs.getByName("debug")
        }
        debug {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }
}

dependencies {
    compileOnly("io.github.libxposed:api:102.0.0")
}
