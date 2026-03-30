pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

val projectNameMavenName = "kross-io"
rootProject.name = projectNameMavenName

include(":KcrossIO")
// added this to solve a problem with the VannikTech publishing plugin (issue #23)
project( ":KcrossIO" ).name = projectNameMavenName