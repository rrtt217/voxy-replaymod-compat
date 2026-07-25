package xyz.rrtt217.voxyreplaycompat.client.mixin;

import com.replaymod.replay.ReplayHandler;
import com.replaymod.replay.ReplayModReplay;
import me.cortex.voxy.common.config.section.SectionSerializationStorage;
import me.cortex.voxy.common.world.WorldSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.io.IOException;

@Mixin(SectionSerializationStorage.class)
public class MixinSectionSerializationStorage {
    @Inject(method = "saveSection", at = @At("HEAD"), cancellable = true)
    private void makeVoxyReadonlyInReplay(WorldSection section, CallbackInfo ci) throws IOException {
        ReplayHandler replayHandler = ReplayModReplay.instance.getReplayHandler();
        if (replayHandler != null) ci.cancel();
    }
}
