package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackPerformanceObligationCycleEngines {
    private FallbackPerformanceObligationCycleEngines() {}

    public static FallbackPerformanceObligationCycleEngine defaultFallbackPerformanceObligationCycleEngine(Registry flags) {
        return new FallbackPerformanceObligationCycleEngine(
                new ArrayList<>(List.of(
                        new CapFallbackPerformanceObligationCycleAdjuster(24971.0),
                        new RoundingFallbackPerformanceObligationCycleAdjuster(0.1),
                        new PercentFallbackPerformanceObligationCycleAdjuster(-20.4),
                        new FallbackPerformanceObligationCycleCapacityOffsetAdjuster(1.71),
                        new FlaggedFallbackPerformanceObligationCycleAdjuster(
                                flags,
                                "fallback-performance-obligation-cycle-manual",
                                -1.7))),
                new ArrayList<>(),
                4.6,
                75912.6);
    }
}
