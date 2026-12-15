plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.4" /* [SC] DO NOT EDIT */

stonecutter parameters {
    swaps["mod_version"] = "\"${property("mod.version")}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    constants["release"] = property("mod.id") != "template"
    if (current.version != "1.8.9") {
        dependencies["fapi"] = node.project.property("deps.fabric_api") as String
    }

    replacements {
        string(eval(current.version, "= 1.8.9")) {
            replace(
                "com.mojang.blaze3d.platform.InputConstants",
                "org.polyfrost.oneconfig.internal.legacy.InputConstants",
            )
            replace(
                "net.minecraft.network.chat.Component",
                "org.polyfrost.oneconfig.internal.legacy.chat.Component",
            )
            replace(
                "com.mojang.blaze3d.platform.NativeImage",
                "org.polyfrost.oneconfig.internal.legacy.NativeImage",
            )
        }

        string(current.parsed < "1.21.11") {
            replace("net.minecraft.Util", "net.minecraft.util.Util")
        }

        string(current.parsed < "26.3") {
            replace("com.mojang.renderpearl.api.buffers", "com.mojang.blaze3d.buffers")
            replace("com.mojang.renderpearl.api.textures", "com.mojang.blaze3d.textures")
            replace("com.mojang.renderpearl.api.GpuFormat", "com.mojang.blaze3d.GpuFormat")
        }

        // ResourceLocation factory helpers only exist from 1.21.2; older versions use constructors
        string(eval(current.version, "< 1.21.2", "> 1.8.9")) {
            replace("ResourceLocation.withDefaultNamespace(", "ResourceLocation(")
            replace("ResourceLocation.fromNamespaceAndPath(", "ResourceLocation(")
            replace("Identifier.withDefaultNamespace(", "Identifier(")
            replace("Identifier.fromNamespaceAndPath(", "Identifier(")
        }

        // MobEffectInstance/PotionUtils take raw effects (not Holders) before 1.20.5
        string(eval(current.version, "< 1.20.5", "> 1.8.9")) {
            replace(".effect.value()", ".effect")
            replace("getKey(potion.value())", "getKey(potion)")
            replace("MobEffectInstance(registry.wrapAsHolder(effect),", "MobEffectInstance(effect,")
            replace(
                "PotionUtils.setPotion(ItemStack(item), BuiltInRegistries.POTION.wrapAsHolder(potion))",
                "PotionUtils.setPotion(ItemStack(item), potion)"
            )
            replace(
                "BuiltInRegistries.MOB_EFFECT.map { BuiltInRegistries.MOB_EFFECT.wrapAsHolder(it) }",
                "BuiltInRegistries.MOB_EFFECT.map { it }"
            )
            replace("private fun example(effect: Holder<MobEffect>,", "private fun example(effect: MobEffect,")
        }
    }
}

stonecutter tasks {
    order("publishModrinth")
    order("publishCurseforge")
}