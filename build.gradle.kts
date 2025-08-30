plugins {
    kotlin("jvm") version "1.9.24"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("io.ktor:ktor-server-netty:2.3.4")
    implementation("io.ktor:ktor-server-core:2.3.4")
    implementation("io.ktor:ktor-server-content-negotiation:2.3.4")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.4")
    implementation("org.jetbrains.kotlin:kotlin-scripting-jsr223:1.9.24")
    implementation("org.jetbrains.kotlin:kotlin-scripting-compiler-embeddable:1.9.24")
    implementation("ch.qos.logback:logback-classic:1.5.13")

}

application {
    application {
        mainClass.set("ServerKt")
    }

}
