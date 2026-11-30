plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.jvm") version "2.0.21" apply false
    id("org.jetbrains.kotlin.multiplatform") version "2.0.21" apply false
}

// These Kotlin sources are compiled in both hosts, with the same packages and module visibility.
val sharedJvmRoots by extra {
    listOf(
        "shared/jvm",
        "plugin/harness",
        "plugin/model/adapters",
        "plugin/standard/cards",
        "plugin/standard/chat",
        "plugin/standard/tasks",
        "plugin/standard/voice",
    ).map { file(it) }
}

// Each directory contributes paths relative to the Android assets and desktop classpath roots.
val sharedAssetDirs by extra {
    listOf(
        file("plugin/standard/ui/resources"),
        file("plugin/harness/resources"),
        file("plugin/standard/voice/resources/assets"),
    )
}
