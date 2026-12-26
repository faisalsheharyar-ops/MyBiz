plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.faisal.mybiz"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.faisal.mybiz"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1-migration-starter"
    }
}
