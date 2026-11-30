// Reduction on a computer: the same conversation core as the phone app, served to a browser.
plugins {
    id("org.jetbrains.kotlin.jvm")
    application
}

val sharedJvmRoots: List<File> by rootProject.extra
val sharedAssetDirs: List<File> by rootProject.extra

sourceSets {
    main {
        kotlin.srcDirs(sharedJvmRoots.map { it.resolve("src") })
        resources.srcDirs(sharedAssetDirs)
        resources.srcDir(rootProject.file("plugin/model/adapters/resources"))
        resources.srcDir(rootProject.file("plugin/standard/voice/resources/android/raw"))
    }
}

val localTts = layout.buildDirectory.dir("local-tts")
val prepareTts by tasks.registering(Exec::class) {
    val script = rootProject.file("tools/models/fetch-models.sh")
    inputs.file(script)
    inputs.property("host", System.getProperty("os.name") + System.getProperty("os.arch"))
    outputs.dir(localTts)
    commandLine("bash", script, "--desktop")
}

dependencies {
    implementation(files(localTts.map { it.file("sherpa-onnx-jvm.jar") }).builtBy(prepareTts))
    runtimeOnly(files(localTts.map { it.file("sherpa-onnx-native.jar") }).builtBy(prepareTts))
    implementation(project(":shared"))
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    implementation("org.json:json:20240303")
}

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("com.mindtravel.reduction.desktop.MainKt")
    applicationName = "reduction"
    // A plain IPv4 listener: the only kind Windows forwards "localhost" to when this runs inside WSL.
    applicationDefaultJvmArgs = listOf("-Djava.net.preferIPv4Stack=true")
}

distributions.main {
    contents.from(localTts.map { it.dir("tts-aishell3") }) {
        into("models/tts-aishell3")
    }
}

tasks.named<JavaExec>("run") {
    systemProperty("reduction.tts.dir", localTts.get().dir("tts-aishell3").asFile.absolutePath)
}
