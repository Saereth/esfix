package com.breakinblocks.esfix.mixin;

import cn.leolezury.eternalstarlight.common.util.ESBookUtil;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Mixin to cache ESBookUtil.getOrCreateBookProgressions() results.
 * The original implementation hits data storage on every call, which happens
 * for every inventory slot every 200 ticks, causing significant TPS lag.
 */
@Mixin(ESBookUtil.class)
public class ESBookUtilMixin {

    @Unique
    private static final Map<ServerLevel, CachedProgression> esfix$progressionCache = new WeakHashMap<>();

    @Unique
    private static final long CACHE_DURATION_MS = 5000; // 5 second cache

    @Inject(method = "getOrCreateBookProgressions", at = @At("HEAD"), cancellable = true, remap = false)
    private static void esfix$cacheGetOrCreateBookProgressions(ServerLevel level, CallbackInfoReturnable<Map<String, Boolean>> cir) {
        if (level == null) return;

        long currentTime = System.currentTimeMillis();

        CachedProgression cached = esfix$progressionCache.get(level);
        if (cached != null && (currentTime - cached.timestamp) < CACHE_DURATION_MS) {
            cir.setReturnValue(cached.progressions);
            return;
        }
    }

    @Inject(method = "getOrCreateBookProgressions", at = @At("RETURN"), remap = false)
    private static void esfix$storeInCache(ServerLevel level, CallbackInfoReturnable<Map<String, Boolean>> cir) {
        if (level == null) return;

        Map<String, Boolean> result = cir.getReturnValue();
        if (result != null) {
            esfix$progressionCache.put(level, new CachedProgression(result, System.currentTimeMillis()));
        }
    }

    @Unique
    private record CachedProgression(Map<String, Boolean> progressions, long timestamp) {}
}
