package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPerformanceObligationGroupEngines {
    private FallbackPerformanceObligationGroupEngines() {}

    public static FallbackPerformanceObligationGroupEngine defaultFallbackPerformanceObligationGroupEngine() {
        return new FallbackPerformanceObligationGroupEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackPerformanceObligationGroupAdjuster(
                                new ArrayList<>(List.of(1031.0, 6128.0)),
                                new ArrayList<>(List.of(1.05, 1.15))),
                        new FallbackPerformanceObligationGroupQuantityOffsetAdjuster(1.95),
                        new UnitFallbackPerformanceObligationGroupAdjuster(new HashMap<>(Map.of("retail", 1.3))),
                        new MinimumFallbackPerformanceObligationGroupAdjuster(42.5),
                        new PercentFallbackPerformanceObligationGroupAdjuster(-16.6),
                        new CapFallbackPerformanceObligationGroupAdjuster(743.0))),
                new ArrayList<>(),
                1.6,
                73918.5);
    }
}
