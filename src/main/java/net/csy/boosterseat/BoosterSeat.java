package net.csy.boosterseat;

import net.csy.boosterseat.block.ModBlocks;
import net.csy.boosterseat.item.ModItemGroups;
import net.csy.boosterseat.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BoosterSeat implements ModInitializer {
	public static final String MOD_ID = "boosterseat";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		LOGGER.info("BoosterSeat has Escaped and is now Free!");
	}
}