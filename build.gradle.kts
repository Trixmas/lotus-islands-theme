plugins {
    id("java")
    id("org.jetbrains.intellij.platform") version "2.10.5"
}

group = "fr.moussax"
version = providers.gradleProperty("pluginVersion").getOrElse("1.1.4")

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        intellijIdea("2025.3")
    }
}

intellijPlatform {
    instrumentCode = false
    buildSearchableOptions = false

    pluginConfiguration {
        changeNotes = providers.environmentVariable("RELEASE_NOTES").getOrElse("")
    }

    publishing {
        token = providers.environmentVariable("PUBLISH_TOKEN")
    }
}
