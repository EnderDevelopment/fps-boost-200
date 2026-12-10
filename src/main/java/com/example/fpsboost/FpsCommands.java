package com.example.fpsboost;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;

public final class FpsCommands {

    private FpsCommands() {
    }

    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(ClientCommands.literal("fpsboost")
                    .executes(context -> showStatus(context.getSource()))
                    .then(ClientCommands.literal("on")
                            .executes(context -> enableBoost(context.getSource())))
                    .then(ClientCommands.literal("off")
                            .executes(context -> disableBoost(context.getSource()))));
        });
    }

    private static int showStatus(FabricClientCommandSource source) {
        source.sendFeedback(net.minecraft.network.chat.Component.literal(
                "[FPS Boost] " + FpsOptimizer.status(Minecraft.getInstance())));
        return Command.SINGLE_SUCCESS;
    }

    private static int enableBoost(FabricClientCommandSource source) {
        FpsOptimizer.apply();
        return Command.SINGLE_SUCCESS;
    }

    private static int disableBoost(FabricClientCommandSource source) {
        FpsOptimizer.restore();
        return Command.SINGLE_SUCCESS;
    }
}
