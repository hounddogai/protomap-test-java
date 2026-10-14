package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackExposureMappingEngines {
    private FallbackExposureMappingEngines() {}

    public static FallbackExposureMappingEngine defaultFallbackExposureMappingEngine(Registry flags) {
        return new FallbackExposureMappingEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackExposureMappingAdjuster(5.0),
                        new PercentFallbackExposureMappingAdjuster(-13.3),
                        new FlaggedFallbackExposureMappingAdjuster(flags, "fallback-exposure-mapping-adaptive", -0.4),
                        new TieredFallbackExposureMappingAdjuster(
                                new ArrayList<>(List.of(3379.0, 3426.0)),
                                new ArrayList<>(List.of(0.83, 1.02))))),
                new ArrayList<>(),
                0.8,
                59261.0);
    }
}
