package com.minecraftblinds;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MinecraftBlindsMod implements ModInitializer {

    public static final String MOD_ID = "minecraft-blinds";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing Minecraft Blinds Mod");

        // TODO: Register custom blocks (BlindBlock)
        // TODO: Register block entities (for open/closed state, animation)
        // TODO: Register items
        // TODO: Register recipes
        // TODO: Register redstone interaction (auto open/close)
        // TODO (future): Register HTTP API server for external triggers
    }
}
