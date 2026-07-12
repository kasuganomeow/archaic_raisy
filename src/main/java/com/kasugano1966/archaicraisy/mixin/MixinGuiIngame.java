/* SPDX-License-Identifier: LGPL-3.0-or-later */
/* Copyright 2026 KasuganoMeow(Kasugano1966) */
/*
 * This file is part of Archaic Raisy.
 * Archaic Raisy is free software: you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the
 * Free Software Foundation, either version 3 of the License, or (at your option)
 * any later version.
 * Archaic Raisy is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for
 * more details.
 * You should have received a copy of the GNU Lesser General Public License along
 * with Archaic Raisy. If not, see <https://www.gnu.org/licenses/>.
 */

package com.kasugano1966.archaicraisy.mixin;

import net.minecraftforge.client.GuiIngameForge;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = GuiIngameForge.class, remap = false)
public class MixinGuiIngame {

    // Move hotbar up 2px
    @Inject(method = "renderHotbar", at = @At("HEAD"))
    private void onRenderHotbarHead(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(method = "renderHotbar", at = @At("RETURN"))
    private void onRenderHotbarReturn(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPopMatrix();
    }

    // Move other up 2px
    @Inject(
        method = { "renderExperience", "renderHealth", "renderFood", "renderArmor", "renderAir", "renderHealthMount",
            "renderJumpBar", "renderToolHightlight" },
        at = @At("HEAD"))
    private void onRenderHUDElementsHead(int width, int height, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(
        method = { "renderExperience", "renderHealth", "renderFood", "renderArmor", "renderAir", "renderHealthMount",
            "renderJumpBar", "renderToolHightlight" },
        at = @At("RETURN"))
    private void onRenderHUDElementsReturn(int width, int height, CallbackInfo ci) {
        GL11.glPopMatrix();
    }

    // Make render bottom of hotbar correctly
    // Auxiliary methods
    private void changeSelectionBoxHeight(Args args) {
        int textureX = args.get(2);
        int textureY = args.get(3);
        int width = args.get(4);
        int height = args.get(5);

        if (textureX == 0 && textureY == 22 && width == 24 && height == 22) {
            args.set(5, 24);
        }
    }

    // Deobfuscated (MCP)
    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/GuiIngameForge;drawTexturedModalRect(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsMCP1(Args args) {
        changeSelectionBoxHeight(args);
    }

    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;drawTexturedModalRect(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsMCP2(Args args) {
        changeSelectionBoxHeight(args);
    }

    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;drawTexturedModalRect(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsMCP3(Args args) {
        changeSelectionBoxHeight(args);
    }

    // Obfuscated (SRG)
    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraftforge/client/GuiIngameForge;func_73729_b(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsSRG1(Args args) {
        changeSelectionBoxHeight(args);
    }

    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;func_73729_b(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsSRG2(Args args) {
        changeSelectionBoxHeight(args);
    }

    @ModifyArgs(
        method = "renderHotbar",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiIngame;func_73729_b(IIIIII)V"),
        require = 0,
        remap = false)
    private void modifyArgsSRG3(Args args) {
        changeSelectionBoxHeight(args);
    }
}
