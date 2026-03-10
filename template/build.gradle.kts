import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.kotlin.dsl.build

plugins {
    id("com.gradleup.shadow")
    java
}

group = "ru.gulash.home.test"
version = "1.0-SNAPSHOT"


java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    implementation(libs.logback.classic)
}

tasks {
    named<ShadowJar>("shadowJar") {
        archiveBaseName.set("my-jar-name-if-needed")
        archiveVersion.set("0.1")
        archiveClassifier.set("") // без суффикса "-all"
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        mergeServiceFiles() // Если используем на Spring
        manifest {
            attributes(mapOf("Main-Class" to "ru.gulash.home.Main"))
        }
    }

    build {
        dependsOn(shadowJar) // типобезопасная зависимость
    }
}

