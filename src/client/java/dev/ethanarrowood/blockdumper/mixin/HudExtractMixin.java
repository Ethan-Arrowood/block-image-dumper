package dev.ethanarrowood.blockdumper.mixin;

import dev.ethanarrowood.blockdumper.BlockImageDumperMod;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Injects at the RETURN of Hud.extractRenderState so we can add our item-icon
 * draw calls directly to the GuiGraphicsExtractor.  This bypasses the Fabric
 * HudElementRegistry entirely (addLast targets the SUBTITLES root layer which
 * has no Fabric mixin wrapper and is never invoked).
 *
 * Pre-26.2 this method lived on Gui; 26.2 split the per-frame HUD extraction
 * out into the new Hud class.  26.4 dropped its DeltaTracker parameter, which
 * now comes from GuiGraphicsExtractor.deltaTracker().
 */
@Mixin(Hud.class)
public abstract class HudExtractMixin {

    @Inject(
        method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V",
        at = @At("RETURN")
    )
    private void blockDumper_onExtract(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        BlockImageDumperMod.onGuiExtract(graphics);
    }
}
