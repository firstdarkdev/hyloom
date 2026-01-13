package com.hypherionmc.hyloom.plugin

import com.hypherionmc.hyloom.utils.HyloomUtils
import org.gradle.api.Project
import org.gradle.api.provider.Property
import java.nio.file.Path

open class HyloomExtension(project: Project) {

    val hytaleBuild: Property<String> = project.objects.property(String::class.java).convention("latest")
    val patchLine: Property<String> = project.objects.property(String::class.java).convention("release")
    val hytaleInstallPath: Property<Path> = project.objects.property(Path::class.java).convention(HyloomUtils.getHytalePath(patchLine.get(), hytaleBuild.get()))
    val hytaleAssetPath: Property<Path> = project.objects.property(Path::class.java).convention(HyloomUtils.getHytaleAssetPath(patchLine.get(), hytaleBuild.get()))
    val runConfiguration: Property<Boolean> = project.objects.property(Boolean::class.java).convention(true)
}