plugins {
    id("java")
    id("org.seasar.doma.codegen") version "2.0.0"
}

group = "com.example"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

repositories {
    mavenCentral()
}

dependencies {
    // Doma2
    implementation("org.seasar.doma:doma-core:2.55.0")
    annotationProcessor("org.seasar.doma:doma-processor:2.55.0")
    
    // Database
    implementation("com.h2database:h2:2.2.224")
    implementation("com.zaxxer:HikariCP:5.1.0")
    
    // Logging
    implementation("org.slf4j:slf4j-api:2.0.9")
    implementation("ch.qos.logback:logback-classic:1.4.14")
    
    // Testing
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

// Doma Codegen-š
domaCodegen {
    database {
        driver = "org.h2.Driver"
        url = "jdbc:h2:mem:tutorial;DB_CLOSE_DELAY=-1"
        user = "sa"
        password = ""
    }
}