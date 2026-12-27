package me.decce.progresspeek.mixins;

import me.decce.progresspeek.ProgressPeekMod;
import me.decce.progresspeek.api.ProgressPeekAPI;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.LoadingOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoadingOverlay.class)
public class LoadingOverlayMixin {
    @Shadow
    private float currentProgress;

    //? if >=26.4 {
    /*@Inject(method = "extractRenderState", at = @At("RETURN"))
    private void progresspeek$updateProgress(GuiGraphics guiGraphics, CallbackInfo ci) {
    *///? } elif >=26 {
    /*@Inject(method = "extractRenderState", at = @At("RETURN"))
    private void progresspeek$updateProgress(GuiGraphics guiGraphics, int i, int j, float f, CallbackInfo ci) {
    *///? } else {
    @Inject(method = "render", at = @At("RETURN"))
    private void progresspeek$updateProgress(GuiGraphics guiGraphics, int i, int j, float f, CallbackInfo ci) {
    //? }
        //noinspection ConstantValue
        if (this == (Object) ProgressPeekMod.getOverlay()) {
            ProgressPeekMod.API.setStatus(ProgressPeekAPI.Status.NORMAL);
            ProgressPeekMod.API.setValue(this.currentProgress);
        }
    }
}
