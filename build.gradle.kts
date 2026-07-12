plugins {
    id("java")
    id("xyz.jpenilla.run-paper") version "3.0.2"
    id("com.gradleup.shadow") version "9.5.1"
}

group = "io.github.brothanb"
version = "1.4"

var mcversion = "26.1.2"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    // maven("https://repo.bstats.org/content/repositories/releases/" )
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")
    implementation("org.bstats:bstats-bukkit:3.2.1")
}



tasks {
    processResources {
        val props = mapOf(
            "version" to version,
            "mcversion" to mcversion,
        )
        inputs.properties(props)
        //filteringCharset("UTF-8")
        filesMatching("paper-plugin.yml") {
            expand(props)
        }
    }

    jar {
        manifest {
            attributes["paperweight-mappings-namespace"] = "mojang"
        }
    }

    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion(mcversion)
    }

    shadowJar {
        // Relocate the bStats package to avoid conflicts with other plugins
        relocate( "org.bstats", "io.github.brothanb.tphome.bstats")
    }

    build {
        dependsOn(shadowJar)
    }

}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
