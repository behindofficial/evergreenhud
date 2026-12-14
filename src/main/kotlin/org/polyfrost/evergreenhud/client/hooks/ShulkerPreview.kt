package org.polyfrost.evergreenhud.client.hooks

//? if > 1.8.9 {
import net.minecraft.core.NonNullList
//? if >= 1.20.5
//import net.minecraft.core.component.DataComponents
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.ShulkerBoxBlock
import org.polyfrost.oneconfig.utils.v1.dsl.mc

const val SHULKER_SLOTS = 27

val ItemStack.isShulkerBox: Boolean
    get() = (item as? BlockItem)?.block is ShulkerBoxBlock

fun Player.heldShulkerBox(): ItemStack? =
    mainHandItem.takeIf { it.isShulkerBox } ?: offhandItem.takeIf { it.isShulkerBox }

fun ItemStack.shulkerContents(): NonNullList<ItemStack> =
    NonNullList.withSize(SHULKER_SLOTS, ItemStack.EMPTY).also { out ->
        //? if >= 1.20.5 {
        get(DataComponents.CONTAINER)?.copyInto(out)
        //?} else {
        /*val tag = tag?.getCompound("BlockEntityTag") ?: return@also
        val items = tag.getList("Items", 10)
        for (i in 0 until items.size()) {
            val itemTag = items.getCompound(i)
            val slot = itemTag.getByte("Slot").toInt()
            if (slot in 0 until SHULKER_SLOTS) out[slot] = ItemStack.of(itemTag)
        }
        *///?}
    }

object ShulkerPreview {
    class Slot(val x: Float, val y: Float, val size: Float, val stack: ItemStack)

    @JvmStatic
    var pinnedStack: ItemStack? = null
        private set

    private const val STALE_AFTER_NANOS = 250_000_000L

    private var slots: List<Slot> = emptyList()
    private var owner: Any? = null
    private var publishedAt = 0L

    @JvmStatic
    fun togglePin() {
        pinnedStack = if (pinnedStack != null) null else mc.player?.heldShulkerBox()?.copy()
    }

    fun publishSlots(owner: Any, slots: List<Slot>) {
        this.owner = owner
        this.slots = slots
        publishedAt = System.nanoTime()
    }

    fun clearSlots(owner: Any) {
        if (this.owner === owner) slots = emptyList()
    }

    @JvmStatic
    fun consumeHovered(mouseX: Int, mouseY: Int): ItemStack? {
        if (System.nanoTime() - publishedAt >= STALE_AFTER_NANOS) slots = emptyList()
        return slots.firstOrNull {
            mouseX >= it.x && mouseX < it.x + it.size && mouseY >= it.y && mouseY < it.y + it.size
        }?.stack
    }
}
//?}
