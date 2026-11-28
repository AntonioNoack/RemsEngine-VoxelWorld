package me.anno.remcraft.rendering.v2

import me.anno.ecs.components.mesh.material.Material
import me.anno.gpu.pipeline.PipelineStage
import me.anno.gpu.shader.GPUShader
import me.anno.gpu.texture.Clamping
import me.anno.gpu.texture.Filtering
import me.anno.gpu.texture.TextureCache
import me.anno.gpu.texture.TextureLib
import me.anno.utils.OS.res
import org.joml.Vector2i

class TextureMaterial : Material() {

    init {
        shader = TextureShader
    }

    override fun bind(shader: GPUShader) {
        super.bind(shader)

        val array = TextureCache.getTextureArray(source, atlasTiles)
        val tex = array ?: TextureLib.whiteTex2da
        tex.bind(shader, "diffuseMapArray", Filtering.NEAREST, Clamping.REPEAT)
    }

    override fun equals(other: Any?) = other === this
    override fun hashCode(): Int = 0

    companion object {
        val atlasTiles = Vector2i(32, 32)
        val source = res.getChild("textures/blocks/Blocks.png")

        val solid = TextureMaterial()
        val fluid = TextureMaterial().apply { pipelineStage = PipelineStage.TRANSPARENT }
    }
}