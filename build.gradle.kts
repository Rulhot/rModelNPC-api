plugins {
    `java-library`
    `maven-publish`
}

group = providers.environmentVariable("GROUP").getOrElse("ru.rulhot")
version = providers.environmentVariable("VERSION").getOrElse("1.1")

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.4-R0.1-SNAPSHOT")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
    withSourcesJar()
}

publishing {
    publications {
        create<MavenPublication>("api") {
            artifactId = "rModelNPC-api"
            from(components["java"])
        }
    }
}

