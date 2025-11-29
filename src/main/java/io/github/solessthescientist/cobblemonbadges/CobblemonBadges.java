package io.github.solessthescientist.cobblemonbadges;

import io.github.solessthescientist.cobblemonbadges.init.Iteminit;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CobblemonBadges implements ModInitializer {
	public static final String MOD_ID = "cobblemon-badges";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Loading...");
        Iteminit.load();
	}

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}