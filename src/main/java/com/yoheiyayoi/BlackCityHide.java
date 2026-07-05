package com.yoheiyayoi;

import com.yoheiyayoi.command.CommandRegister;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlackCityHide implements ModInitializer {
	public static final String MOD_ID = "blackcity-hide";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Hello World from BlackCityHide!");

		CommandRegister.register();
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
