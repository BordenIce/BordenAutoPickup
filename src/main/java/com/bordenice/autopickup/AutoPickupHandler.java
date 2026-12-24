package com.bordenice.autopickup;

import java.util.Iterator;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockDropsEvent;

@EventBusSubscriber(modid = BordenAutoPickup.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public final class AutoPickupHandler {
    private AutoPickupHandler() {}

    @SubscribeEvent
    public static void onBlockDrops(BlockDropsEvent event) {
        Entity breaker = event.getBreaker();

        // Only collect drops when a real player broke the block.
        if (!(breaker instanceof Player player) || player.isSpectator()) {
            return;
        }

        Iterator<ItemEntity> iterator = event.getDrops().iterator();

        while (iterator.hasNext()) {
            ItemEntity dropEntity = iterator.next();
            ItemStack stack = dropEntity.getItem();

            if (stack.isEmpty()) {
                iterator.remove();
                continue;
            }

            // Inventory#add mutates the passed stack and leaves any remainder in it.
            player.getInventory().add(stack);

            // Remove the world drop only if the entire stack fitted.
            if (stack.isEmpty()) {
                iterator.remove();
            } else {
                dropEntity.setItem(stack);
            }
        }
    }
}
