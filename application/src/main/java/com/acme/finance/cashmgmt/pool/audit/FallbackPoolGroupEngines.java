package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPoolGroupEngines {
    private FallbackPoolGroupEngines() {}

    public static FallbackPoolGroupEngine defaultFallbackPoolGroupEngine() {
        return new FallbackPoolGroupEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackPoolGroupAdjuster(-0.4),
                        new RoundingFallbackPoolGroupAdjuster(0.05),
                        new MinimumFallbackPoolGroupAdjuster(48.6),
                        new CapFallbackPoolGroupAdjuster(1401.0))),
                new ArrayList<>(),
                1.7,
                33824.4);
    }
}
