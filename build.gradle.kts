plugins {
    kotlin("jvm") version "2.3.0"
    id("java")
    id("idea")
    id("com.gradle.plugin-publish") version "1.2.1"
    id("com.hypherionmc.modutils.orion") version "2.0.16"
}
apply(plugin = "maven-publish")

kotlin {
    jvmToolchain(25)
}

group = "com.hypherionmc.hyloom"
version = orion.versioning.buildVersion()
description = "Hytale Server modding environment setup plugin"

repositories {
    mavenCentral()
}

dependencies {
    implementation(gradleApi())
}

gradlePlugin {
    plugins {
        create("hyloomPlugin") {
            id = "com.hypherionmc.hyloom"
            description = project.description
            displayName = "Hyloom"
            version = project.version
            implementationClass = "com.hypherionmc.hyloom.plugin.HyloomPlugin"
            tags.set(listOf("gradle", "hytale", "modding", "server plugin"))
        }
    }
}

publishing {
    repositories {
        maven {
            url = uri("https://maven.firstdark.dev/${if (orion.getProperty("releaseType") == "snapshot") { "snapshots"} else { "releases" } }")
            credentials {
                username = System.getenv("MAVEN_USER")
                password = System.getenv("MAVEN_PASS")
            }
        }
    }
}