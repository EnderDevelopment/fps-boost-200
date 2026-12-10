package com.example.fpsboost;

import net.fabricmc.api.ModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

/**
 * FPS optimization mod. Applies a performance-friendly
 * graphics profile on startup and exposes /fpsboost commands so the
 * player can enable, disable or check the optimization at any time.
 */
public class FpsBoostMod implements ModInitializer {

    public static final String MOD_ID = "fpsboost";
    private static boolean active = false;

    @Override
    public void onInitialize() {
        FpsCommands.init();
        // Apply the boost profile once the game is fully ready.
        FpsOptimizer.apply();
    }

    public static boolean isActive() {
        return active;
    }

    public static void setActive(boolean value) {
        active = value;
    }

    public static void sendMessage(Minecraft client, String message) {
        if (client.player != null) {
            client.player.sendSystemMessage(Component.literal("[FPS Boost] " + message));
        }
    }
}
