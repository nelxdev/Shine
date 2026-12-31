package com.bloom.mixin.client;

import com.bloom.client.render.BloomPostProcessor;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@Inject(method = "render", at = @At("RETURN"))
	private void shine$runBloomPipeline(CallbackInfo ci) {
		BloomPostProcessor.onLevelRendered();
	}
}
