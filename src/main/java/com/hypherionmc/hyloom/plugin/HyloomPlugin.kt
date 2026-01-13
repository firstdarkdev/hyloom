package com.hypherionmc.hyloom.plugin

import com.hypherionmc.hyloom.Constants
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.tasks.JavaExec
import org.gradle.api.tasks.SourceSetContainer
import java.nio.file.Files

class HyloomPlugin: Plugin<Project> {

    override fun apply(project: Project) {
        project.logger.lifecycle("[Hyloom] Plugin Version: ${Constants.pluginVersion}")
        project.apply(mapOf("plugin" to "java"))
        project.apply(mapOf("plugin" to "idea"))

        val hyloom = project.extensions.create("hyloom", HyloomExtension::class.java, project)
        val hytalePath = hyloom.hytaleInstallPath.get()

        if (!Files.exists(hytalePath)) {
            throw GradleException("Hytale Install Path [$hytalePath] does not exist. Please make sure you have the game installed, or alternatively, set the path using the `hytaleInstallPath` property")
        }

        project.logger.info("[Hyloom] Supplying Hytale Server jar to project")
        project.dependencies.add("implementation", project.files(hytalePath))

        if (hyloom.runConfiguration.getOrElse(false)) {
            project.tasks.register("runHytaleServer", JavaExec::class.java) {
                it.group = "hyloom"
                it.description = "Run Hytale server"
                it.mainClass.set("com.hypixel.hytale.Main")

                val sourceSets = project.extensions.getByType(SourceSetContainer::class.java)
                it.classpath = sourceSets.getByName("main").runtimeClasspath

                it.doFirst {
                    project.logger.lifecycle("[Hyloom] Starting Hytale server")
                }

                it.args(
                    "--allow-op",
                    "--disable-sentry",
                    "--auth-mode=authenticated",
                    "--assets=${hyloom.hytaleAssetPath.get()}",
                    "--mods=${project.file("src/main").absolutePath}",
                )

                it.workingDir = project.layout.buildDirectory.dir("run/server").get().asFile
                it.workingDir.mkdirs()
                it.standardInput = System.`in`
            }
        }

    }
}