package me.anno.remcraft.block

import me.anno.image.Image
import me.anno.image.ImageCache
import me.anno.maths.Maths.clamp
import me.anno.utils.Color.a
import me.anno.utils.Color.b
import me.anno.utils.Color.g
import me.anno.utils.Color.r
import me.anno.utils.Color.rgba
import me.anno.utils.OS.res

object BlockColor {

    const val NUM_TEX_X = 32
    const val NUM_TEX_Y = 32

    private val colors = run {
        val blocksTexFile = res.getChild("textures/blocks/Blocks.png")
        val image = ImageCache[blocksTexFile].waitFor()
            ?: error("Requiring $blocksTexFile for BlockColor")
        val colors = IntArray(NUM_TEX_X * NUM_TEX_Y)
        val tileSize = 16
        for (y in 0 until NUM_TEX_Y) {
            for (x in 0 until NUM_TEX_X) {
                val x0 = x * tileSize
                val y0 = y * tileSize
                image.getAverageColor(x0, y0, x0 + tileSize, y0 + tileSize)
            }
        }
        colors
    }

    private fun Image.getAverageColor(x0: Int, y0: Int, x1: Int, y1: Int): Int {
        var r = 0
        var g = 0
        var b = 0
        var a = 0
        for (y in y0 until y1) {
            for (x in x0 until x1) {
                val color = getRGB(x, y)
                r += color.r()
                g += color.g()
                b += color.b()
                a += color.a()
            }
        }
        val count = (x1 - x0) * (y1 - y0)
        return rgba(r / count, g / count, b / count, a / count)
    }

    fun getBlockColor(texId: Int): Int = colors[clamp(texId, 0, colors.lastIndex)]
}