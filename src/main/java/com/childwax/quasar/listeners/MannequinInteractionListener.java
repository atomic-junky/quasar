package com.childwax.quasar.listeners;

import com.childwax.quasar.Quasar;
import com.childwax.quasar.registry.MannequinRegistry;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class MannequinInteractionListener {
    public static void register() {
        UseEntityCallback.EVENT.register(MannequinInteractionListener::entityCallback);
    }

    private static InteractionResult entityCallback(Player player, Level level, InteractionHand hand, Entity entity, EntityHitResult hitResult) {
        if (!(player instanceof ServerPlayer serverPlayer)
                || hand != InteractionHand.MAIN_HAND
                || MannequinRegistry.get(entity.getUUID()) == null) {
            return InteractionResult.PASS;
        }

        MannequinRegistry.Entry entry = MannequinRegistry.get(entity.getUUID());
        if (entry == null) return InteractionResult.PASS;

        Quasar.sendToServer(serverPlayer, entry.server());
        return InteractionResult.CONSUME;
    }
}

