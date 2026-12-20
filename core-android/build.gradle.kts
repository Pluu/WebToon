plugins {
    id("pluu.android.library")
}

android {
    namespace = "com.pluu.webtoon.core"
}

dependencies {
    implementation(libs.androidX.activity)
    implementation(libs.androidX.appcompat)
    implementation(libs.androidX.core)
    implementation(libs.androidX.fragment)

    testImplementation(libs.androidX.arch.coreTesting)
    testImplementation(libs.androidX.lifecycle.runtimeTesting)
    testImplementation(libs.junit)
}