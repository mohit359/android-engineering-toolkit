pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositories { google(); mavenCentral() } }
rootProject.name = "android-engineering-toolkit"
include(":mvi-core", ":network-result", ":secure-store")
