plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktor)
}

group = "com.example"
version = "0.0.1"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

dependencies {
    
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.logback.classic)
    implementation(libs.ktor.server.config.yaml)

   
    testImplementation("io.ktor:ktor-server-tests-jvm:2.3.11") 
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:1.9.24") 
    testImplementation("io.ktor:ktor-client-content-negotiation:2.3.11") 
}


