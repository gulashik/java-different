rootProject.name = "template"

pluginManagement {
    plugins {
        id("com.gradleup.shadow") version "9.3.2" // Use the latest version // после Gradle 9
    }

    repositories {
        gradlePluginPortal()   // официальный портал плагинов Gradle (по умолчанию)
        mavenCentral()         // Maven Central
    }
}

dependencyResolutionManagement {
    // Политика: как относиться к репозиториям в build.gradle.kts подпроектов
    // FAIL_ON_PROJECT_REPOS - Ошибка, если подпроект объявляет репозитории -> Новые проекты, строгий контроль
    // PREFER_SETTINGS Репозитории из settings имеют приоритет -> Переход от legacy
    // PREFER_PROJECT Репозитории подпроекта имеют приоритет -> Устаревший default
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS) // опционально default -> PREFER_PROJECT


    repositories { // репозитории ДЛЯ ЗАВИСИМОСТЕЙ проектов и подпроектов, а не ПЛАГИНОВ как в pluginManagement
        mavenCentral()
    }

    versionCatalogs {
        create("libs") {
            // implementation("ch.qos.logback:logback-classic:1.5.32")
            version("logback", "1.5.32")
            library("logback-classic", "ch.qos.logback", "logback-classic").versionRef("logback")
        }
    }

}