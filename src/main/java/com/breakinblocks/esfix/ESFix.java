package com.breakinblocks.esfix;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(ESFix.MOD_ID)
public class ESFix {
    public static final String MOD_ID = "esfix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public ESFix(IEventBus modEventBus) {
        LOGGER.info("ESFix loaded - caching Eternal Starlight book progressions");
    }
}
