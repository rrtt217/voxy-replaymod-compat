package xyz.rrtt217.voxyreplaycompat.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.replaymod.replay.ReplayModReplay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

import static xyz.rrtt217.voxyreplaycompat.VoxyReplayModCompat.LOGGER;

public class VoxyReplayModCompatClient implements ClientModInitializer {
	public static final KeyMapping DEBUG_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
			"key.voxyreplaycompat.debug", // The translation key of the name shown in the Controls screen
			InputConstants.Type.KEYSYM, // This key mapping is for Keyboards by default
			InputConstants.KEY_F9, // The default keycode
			KeyMapping.Category.DEBUG // The category translation key used to categorize in the Controls screen
			)
	);
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ClientTickEvents.END_CLIENT_TICK.register(minecraft -> {
			while (DEBUG_KEY.consumeClick()) {
				LOGGER.info("ReplayMod replayHandler: {}", ReplayModReplay.instance.getReplayHandler());
			}
		});
	}
}