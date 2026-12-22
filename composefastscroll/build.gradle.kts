plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
    signing
}

val libraryName = providers.gradleProperty("libraryName")
val libraryDescription = providers.gradleProperty("libraryDescription")
val libraryRepository = providers.gradleProperty("libraryRepository").get()
val libraryUrl = "https://github.com/$libraryRepository"

android {
    namespace = "com.jahirtrap.composefastscroll"
    compileSdk = 37
    compileSdkMinor = 1

    defaultConfig {
        minSdk = 24
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
            withJavadocJar()
        }
    }
}

dependencies {
    api(libs.androidx.compose.foundation)
    api(libs.androidx.compose.ui)
}

publishing {
    publications {
        register<MavenPublication>("release") {
            afterEvaluate { from(components["release"]) }

            pom {
                name = libraryName
                description = libraryDescription
                url = libraryUrl
                licenses {
                    license {
                        name = "The Apache License, Version 2.0"
                        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                    }
                }
                developers {
                    developer {
                        id = "jahirxtrap"
                        name = "jahirtrap"
                    }
                }
                scm {
                    connection = "scm:git:git://github.com/$libraryRepository.git"
                    developerConnection = "scm:git:ssh://github.com/$libraryRepository.git"
                    url = libraryUrl
                }
            }
        }
    }
    repositories {
        maven {
            name = "staging"
            url = uri(rootProject.layout.buildDirectory.dir("staging-deploy"))
        }
    }
}

signing {
    val signingKey = System.getenv("GPG_PRIVATE_KEY")
    val signingPassword = System.getenv("GPG_PASSPHRASE")
    if (!signingKey.isNullOrEmpty()) {
        useInMemoryPgpKeys(signingKey, signingPassword)
        sign(publishing.publications["release"])
    }
}
