package xyz.rrtt217.voxyreplaycompat.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.replaymod.recording.handler.ConnectionEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.storage.LevelResource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import static xyz.rrtt217.voxyreplaycompat.VoxyReplayModCompat.LOGGER;

@Mixin(ConnectionEventHandler.class)
public class MixinConnectionEventHandler {
    @Shadow
    @Final
    private static Minecraft mc;
    @ModifyArg(method = "onConnectedToServerEvent", at = @At(value = "INVOKE", target = "Lcom/replaymod/replaystudio/replay/ReplayMetaData;setCustomServerName(Ljava/lang/String;)V"))
    private String changeCustomServerNameToLevelPath(String customServerName, @Local(name = "local") boolean local) {
        if (local && mc.getSingleplayerServer() != null) {
            // The parent of getWorldPath(LevelResource.ROOT) must not be null in Minecraft. So that's it.
            // The uniqueness of this custom name is ensured by filesystem structure.
            // However, renaming world folder will cause disconnection between singleplayer world and replay file.
            return mc.getSingleplayerServer().getWorldPath(LevelResource.ROOT).getParent().getFileName().toString();
        }
        return customServerName;
    }
}
