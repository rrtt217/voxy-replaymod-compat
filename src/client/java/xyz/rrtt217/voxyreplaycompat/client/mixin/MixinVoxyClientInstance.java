package xyz.rrtt217.voxyreplaycompat.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.replaymod.replay.ReplayHandler;
import com.replaymod.replay.ReplayModReplay;
import com.replaymod.replaystudio.replay.ReplayMetaData;
import me.cortex.voxy.client.VoxyClientInstance;
import me.cortex.voxy.common.Logger;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;

import static xyz.rrtt217.voxyreplaycompat.VoxyReplayModCompat.LOGGER;

@Mixin(VoxyClientInstance.class)
public class MixinVoxyClientInstance {
    @Redirect(method = "getBasePath", at = @At(value = "INVOKE", target = "Lme/cortex/voxy/common/Logger;error([Ljava/lang/Object;)V", ordinal = 1))
    private static void cancelLogError(Object[] args){}
    @WrapOperation(method = "getBasePath", at = @At(value = "INVOKE", target = "Ljava/nio/file/Path;resolve(Ljava/lang/String;)Ljava/nio/file/Path;", ordinal = 4))
    private static Path getReplayModBasePath(Path instance, String other, Operation<Path> original, @Local(name = "basePath") Path basePath) {
        Path newBasePath = original.call(instance, other);
        ReplayHandler replayHandler = ReplayModReplay.instance.getReplayHandler();
        if (replayHandler == null){
            // Means we are not in a replay "server", and the error is caused by something else.
            Logger.error("Server info null"); return original.call(instance, other);
        }
        try {
            ReplayMetaData metaData = replayHandler.getReplayFile().getMetaData();
            String customServerName = metaData.getCustomServerName();
            String serverNameOrIp = metaData.getServerName();
            if(metaData.isSingleplayer()){
                newBasePath = Minecraft.getInstance().gameDirectory.toPath().resolve("saves").resolve(customServerName).resolve("voxy");
            }
            else if(Objects.equals(serverNameOrIp, "A Realms Server")){
                newBasePath = basePath.resolve("realms");
            }
            else{
                newBasePath = basePath.resolve(serverNameOrIp.replace(":", "_"));
            }
            LOGGER.info("Server Name/IP:{}", customServerName);
        } catch (IOException e) {
            LOGGER.error("Failed to load Replay File");
        }
        if(!newBasePath.toFile().exists()) {newBasePath = original.call(instance, other); Logger.error("Server info null");}
        return newBasePath;
    }
}
