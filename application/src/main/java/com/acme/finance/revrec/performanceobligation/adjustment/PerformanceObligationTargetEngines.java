package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationTargetEngines {
    private PerformanceObligationTargetEngines() {}

    public static PerformanceObligationTargetEngine defaultPerformanceObligationTargetEngine() {
        return new PerformanceObligationTargetEngine(
                new ArrayList<>(List.of(
                        new CapPerformanceObligationTargetAdjuster(9862.0),
                        new PercentPerformanceObligationTargetAdjuster(8.3),
                        new PerformanceObligationTargetLimitOffsetAdjuster(1.51),
                        new SourcePerformanceObligationTargetAdjuster(
                                new HashMap<>(Map.of("north", 0.76, "online", 1.25, "central", 0.89))))),
                new ArrayList<>(),
                3.9,
                99904.0);
    }
}
