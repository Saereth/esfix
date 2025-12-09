package com.breakinblocks.esfix.util;

import java.util.Map;

public record CachedProgression(Map<String, Boolean> progressions, long timestamp) {}
