package xyz.rrtt217.voxyreplaycompat.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.replaymod.replay.ReplayModReplay;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

import static xyz.rrtt217.voxyreplaycompat.VoxyReplayModCompat.LOGGER;

public class VoxyReplayModCompatClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
	}
}