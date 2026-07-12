/* SPDX-License-Identifier: LGPL-3.0-or-later */
/* Copyright 2026 KasuganoMeow(Kasugano1966) */
/*
This file is part of Archaic Raisy.

Archaic Raisy is free software: you can redistribute it and/or modify it under
the terms of the GNU Lesser General Public License as published by the
Free Software Foundation, either version 3 of the License, or (at your option)
any later version.

Archaic Raisy is distributed in the hope that it will be useful, but WITHOUT
ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for
more details.

You should have received a copy of the GNU Lesser General Public License along
with Archaic Raisy. If not, see <https://www.gnu.org/licenses/>.
*/

package com.kasugano1966.archaicraisy.mixin;

import net.minecraftforge.client.GuiIngameForge;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GuiIngameForge.class, remap = false)
public class MixinGuiIngame {

    @Inject(
        method = "renderHotbar",
        at = @At("HEAD"))
    private void onRenderHotbarHead(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(
        method = "renderHotbar",
        at = @At("RETURN"))
    private void onRenderHotbarReturn(int width, int height, float partialTicks, CallbackInfo ci) {
        GL11.glPopMatrix();
    }

    @Inject(
        method = {
            "renderExperience",
            "renderHealth",
            "renderFood",
            "renderArmor",
            "renderAir",
            "renderHealthMount",
            "renderJumpBar" },
        at = @At("HEAD"))
    private void onRenderHUDElementsHead(int width, int height, CallbackInfo ci) {
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0F, -2.0F, 0.0F);
    }

    @Inject(
        method = {
            "renderExperience",
            "renderHealth",
            "renderFood",
            "renderArmor",
            "renderAir",
            "renderHealthMount",
            "renderJumpBar" },
        at = @At("RETURN"))
    private void onRenderHUDElementsReturn(int width, int height, CallbackInfo ci) {
        GL11.glPopMatrix();
    }
}
