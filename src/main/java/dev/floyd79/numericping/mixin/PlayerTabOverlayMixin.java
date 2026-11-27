package dev.floyd79.numericping.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @ModifyConstant(method = "extractRenderState", constant = @Constant(intValue = 13))
    private int numericping$reserveSpace(int original) {
        return 45;
    }

    @Inject(method = "extractPingIcon", at = @At("HEAD"), cancellable = true)
    private void numericping$drawPing(GuiGraphicsExtractor graphics, int slotWidth,
                                     int x, int y, PlayerInfo info, CallbackInfo ci) {
        int ping = info.getLatency();
        String text = ping < 0 ? "?" : ping + " ms";
        int color = ping < 0 ? 0xFFAAAAAA
                : ping < 100 ? 0xFF55FF55
                : ping < 200 ? 0xFFFFFF55
                : ping < 300 ? 0xFFFFAA00
                : 0xFFFF5555;
        var font = Minecraft.getInstance().font;
        graphics.text(font, text, x + slotWidth - font.width(text) - 2, y, color);
        ci.cancel();
    }
}
