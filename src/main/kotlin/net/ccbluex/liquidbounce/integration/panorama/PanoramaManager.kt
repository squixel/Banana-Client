/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
package net.ccbluex.liquidbounce.integration.panorama

import net.minecraft.client.renderer.CubeMap
import net.minecraft.client.renderer.texture.TextureManager
import net.minecraft.resources.Identifier
import java.util.EnumMap

object PanoramaManager {

    enum class PanoramaType(val displayName: String, val path: String) {
        V_1_12("1.12", "textures/gui/panoramas/1_12/panorama"),
        V_1_20("1.20", "textures/gui/panoramas/1_20/panorama"),
        V_1_21("1.21", "textures/gui/panoramas/1_21_11/panorama"),
        V_26_2("26.2", "textures/gui/panoramas/26_2/panorama"),
    }

    var selected: PanoramaType = PanoramaType.V_26_2
        private set

    private val cubeMaps: MutableMap<PanoramaType, CubeMap> = EnumMap(PanoramaType::class.java)

    fun cycle() {
        val values = PanoramaType.entries
        val idx = (values.indexOf(selected) + 1) % values.size
        selected = values[idx]
    }

    fun registerAll(textureManager: TextureManager) {
        for (type in PanoramaType.entries) {
            val loc = Identifier.fromNamespaceAndPath("liquidbounce", type.path)
            val cm = CubeMap(loc)
            cm.registerTextures(textureManager)
            cubeMaps[type] = cm
        }
    }

    fun getCurrentCubeMap(): CubeMap? = cubeMaps[selected]

}
