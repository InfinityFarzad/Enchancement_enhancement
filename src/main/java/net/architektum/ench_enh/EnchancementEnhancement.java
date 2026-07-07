package net.architektum.ench_enh;

import moriyashiine.enchancement.common.component.level.HoneyTrailComponent;
import moriyashiine.enchancement.common.init.EnchancementLevelComponents;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EnchancementEnhancement implements ModInitializer {
	public static final String MOD_ID = "enchancement-enhancement";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
	}

	//based on moriyas code
	public static boolean isHoneySpot(Entity entity) {
		HoneyTrailComponent component = EnchancementLevelComponents.HONEY_TRAIL.get(entity.level());
		for (HoneyTrailComponent.HoneySpot spot : component.getHoneySpots()) {
			Player player = entity.level().getEntity(spot.getOwnerId());
			return spot.getBox().contains(entity.position()) && (entity.isAttackable() && !entity.isAlliedTo(player) && pl);
		}
		return false;
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
