plugins {
    id("java")
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "sh.miles.awhman"
// Release builds pass -PreleaseVersion=1.2.3 (the GitHub workflow takes it from the git tag).
version = providers.gradleProperty("releaseVersion").getOrElse("1.0.0-SNAPSHOT")

repositories {
    mavenCentral()
    maven(url = "https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    filesMatching("plugin.yml") { expand(props) }
}

tasks.runServer {
    minecraftVersion("26.3")
    // Test setup: WorldGuard cancels the creeper explosions, like on the real server.
    downloadPlugins {
        modrinth("worldedit", "YFnqiUlL") // 7.4.6, Bukkit build (the bare version number resolves to the Fabric/NeoForge jar)
        modrinth("worldguard", "7.0.21")
        // Lets older clients (e.g. a 26.1 test bot) join the 26.3 test server.
        modrinth("viaversion", "5.12.3")
        modrinth("viabackwards", "5.12.3")
    }
}
