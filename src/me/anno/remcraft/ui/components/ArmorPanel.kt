package me.anno.remcraft.ui.components

import me.anno.gpu.drawing.DefaultFonts.monospaceFont
import me.anno.ui.Panel
import me.anno.ui.Style
import me.anno.ui.base.components.AxisAlignment
import me.anno.ui.canvas.Canvas

class ArmorPanel(style: Style) : Panel(style) {

    private val font = monospaceFont

    override fun calculateSize(w: Int, h: Int) {
        super.calculateSize(w, h)
        minH = font.sizeInt
    }

    init {
        weight = 1f
        alignmentX = AxisAlignment.FILL
        alignmentY = AxisAlignment.MAX
        makeBackgroundTransparent()
    }

    override fun draw(canvas: Canvas) {

    }

}