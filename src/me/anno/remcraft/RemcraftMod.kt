package me.anno.remcraft

import me.anno.extensions.mods.Mod
import me.anno.io.saveable.Saveable.Companion.registerCustomClass
import me.anno.remcraft.entity.PlayerEntity

class RemcraftMod : Mod() {

    override fun onPreInit() {
        super.onPreInit()
        registerCustomClass(PlayerEntity())
    }

    companion object {

        //////////////////////////////////////////
        // world: select, then invalidate aabbs //
        //////////////////////////////////////////

        // this is a test for multiple things
        //  - chunk system
        //  - procedural meshes
        //  - perlin generator
        //  - vox cube generator (might change)
        //  - parts of ecs, ui, rendering, ...

        // todo multiplayer test
        // todo ui
        //  - creative
        //  - survival
        // todo save world
        //  - absolute
        //  - delta
        // todo commands & console
        // todo set & mine blocks
        // todo entities

        @JvmStatic
        fun main(args: Array<String>) {
            me.anno.remcraft.rendering.v2.main()
        }

    }

}