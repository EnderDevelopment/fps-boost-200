package com.example.fpsboost;

import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.InactivityFpsLimit;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.network.chat.Component;


/**
 * Applies a performance-optimized graphics profile to the vanilla options.
 * Uses only public option setters so it is safe against obfuscation.
 */
public final class FpsOptimizer {

    private static final int BOOSTED_RENDER_DISTANCE = 8;
    private static final int BOOSTED_SIMULATION_DISTANCE = 6;

    private FpsOptimizer() {
    }

    /** Applies the boost: low graphics preset plus tuned options. */
    public static void apply() {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.options == null) {
            return;
        }
        Options options = client.options;

        options.applyGraphicsPreset(GraphicsPreset.FAST);

        setIntOption(options.renderDistance(), BOOSTED_RENDER_DISTANCE);
        setIntOption(options.simulationDistance(), BOOSTED_SIMULATION_DISTANCE);
        setIntOption(options.framerateLimit(), Options.UNLIMITED_FRAMERATE_CUTOFF);
        setEnumOption(options.cloudStatus(), CloudStatus.OFF);
        setBooleanOption(options.vignette(), false);
        setBooleanOption(options.ambientOcclusion(), false);
        setBooleanOption(options.cutoutLeaves(), true);
        setEnumOption(options.prioritizeChunkUpdates(), PrioritizeChunkUpdates.PLAYER_AFFECTED);
        setEnumOption(options.inactivityFpsLimit(), InactivityFpsLimit.MINIMIZED);

        FpsBoostMod.setActive(true);
        FpsBoostMod.sendMessage(client, "Boost profile applied! Expect a large FPS increase.");
    }

    /** Restores the vanilla "fancy" defaults. */
    public static void restore() {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.options == null) {
            return;
        }
        Options options = client.options;

        options.applyGraphicsPreset(GraphicsPreset.FANCY);

        setIntOption(options.simulationDistance(), 10);
        setIntOption(options.framerateLimit(), 260);
        setEnumOption(options.cloudStatus(), CloudStatus.FANCY);
        setBooleanOption(options.vignette(), true);
        setBooleanOption(options.ambientOcclusion(), true);
        setBooleanOption(options.cutoutLeaves(), false);
        setEnumOption(options.prioritizeChunkUpdates(), PrioritizeChunkUpdates.NONE);
        setEnumOption(options.inactivityFpsLimit(), InactivityFpsLimit.AFK);

        FpsBoostMod.setActive(false);
        FpsBoostMod.sendMessage(client, "Boost disabled, default graphics restored.");
    }

    public static String status(Minecraft client) {
        int fps = client.getFps();
        int renderDistance = client.options.renderDistance().get();
        return "Active: " + FpsBoostMod.isActive()
                + " | Current FPS: " + fps
                + " | Render distance: " + renderDistance;
    }

    private static void setIntOption(OptionInstance<Integer> option, int value) {
        option.set(value);
    }

    private static void setBooleanOption(OptionInstance<Boolean> option, boolean value) {
        option.set(value);
    }

    private static void setEnumOption(OptionInstance<?> option, Object value) {
        @SuppressWarnings("unchecked")
        OptionInstance<Object> cast = (OptionInstance<Object>) option;
        cast.set(value);
    }

}
