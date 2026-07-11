package com.kasugano1966.archaicraisy.mixin;

import net.minecraftforge.client.GuiIngameForge;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiIngameForge.class, remap = false)
public class MixinGuiIngame {

    // 1. 针对快捷栏（单独的方法签名）
    @Inject(method = "renderHotbar", at = @At("HEAD"))
    private void onRenderHotbarHead(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(method = "renderHotbar", at = @At("RETURN"))
    private void onRenderHotbarReturn(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPopMatrix();
    }

    // 2. 针对其他底部 HUD 元素（它们的方法签名完全一致，可以合并注入！）
    // 包含：经验条、血量、饥饿值、护甲值、氧气泡泡、坐骑血量、马匹跳跃条
    @Inject(
        method = { "renderExperience", "renderHealth", "renderFood", "renderArmor", "renderAir", "renderHealthMount",
            "renderJumpBar" },
        at = @At("HEAD"))
    private void onRenderHUDElementsHead(int width, int height, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(
        method = { "renderExperience", "renderHealth", "renderFood", "renderArmor", "renderAir", "renderHealthMount",
            "renderJumpBar" },
        at = @At("RETURN"))
    private void onRenderHUDElementsReturn(int width, int height, CallbackInfo ci) {
        GL11.glPopMatrix();
    }
}
