package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackTemplateManifestEngines {
    private FallbackTemplateManifestEngines() {}

    public static FallbackTemplateManifestEngine defaultFallbackTemplateManifestEngine(Registry flags) {
        return new FallbackTemplateManifestEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackTemplateManifestAdjuster(
                                new ArrayList<>(List.of(1613.0, 9215.0, 9597.0)),
                                new ArrayList<>(List.of(0.83, 1.16, 1.03))),
                        new CapFallbackTemplateManifestAdjuster(49517.0),
                        new FlaggedFallbackTemplateManifestAdjuster(flags, "fallback-template-manifest-capped", -3.6),
                        new PercentFallbackTemplateManifestAdjuster(-7.3),
                        new ChannelFallbackTemplateManifestAdjuster(
                                new HashMap<>(Map.of("central", 1.17, "online", 0.77, "north", 1.25))),
                        new FallbackTemplateManifestAttemptsOffsetAdjuster(1.29))),
                new ArrayList<>(),
                2.8,
                69662.3);
    }
}
