package com.hypherionmc.hyloom.utils

import com.hypherionmc.hyloom.enums.OSType
import org.gradle.api.GradleException
import java.nio.file.Path

object HyloomUtils {

    fun getHytalePath(patchLine: String, gameBuild: String): Path {
        return getHytaleBase(patchLine, gameBuild).resolve("Server/HytaleServer.jar")
    }

    fun getHytaleAssetPath(patchLine: String, gameBuild: String): Path {
        return getHytaleBase(patchLine, gameBuild).resolve("Assets.zip")
    }

    private fun getHytaleBase(patchLine: String, gameBuild: String): Path {
        val userHome = System.getProperty("user.home")
        val hytaleBase = "Hytale/install/$patchLine/package/game/$gameBuild"

        if (getOs() == OSType.WINDOWS) {
            return Path.of("$userHome/AppData/Roaming/$hytaleBase")
        }

        if (getOs() == OSType.MAC) {
            throw GradleException("Mac OS is not yet supported")
        }

        return Path.of("$userHome/.var/app/com.hypixel.HytaleLauncher/data/$hytaleBase")
    }

    fun getOs(): OSType {
        val osName = System.getProperty("os.name").lowercase()

        if (osName.contains("win")) {
            return OSType.WINDOWS
        }

        if (osName.contains("mac")) {
            return OSType.MAC
        }

        return OSType.LINUX
    }

}