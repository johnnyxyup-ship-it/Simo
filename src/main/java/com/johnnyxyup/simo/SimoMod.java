package com.johnnyxyup.simo;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SimoMod implements ModInitializer {
    public static final String MOD_ID = "simo";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Simo initialized.");
    }
}
