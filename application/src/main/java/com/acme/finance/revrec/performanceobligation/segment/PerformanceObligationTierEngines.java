package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationTierEngines {
    private PerformanceObligationTierEngines() {}

    public static PerformanceObligationTierEngine defaultPerformanceObligationTierEngine() {
        return new PerformanceObligationTierEngine(
                new ArrayList<>(List.of(
                        new PercentPerformanceObligationTierAdjuster(-13.4),
                        new UnitPerformanceObligationTierAdjuster(new HashMap<>(Map.of("north", 0.84, "south", 0.92))),
                        new MinimumPerformanceObligationTierAdjuster(20.2),
                        new PerformanceObligationTierTenorDaysOffsetAdjuster(0.56),
                        new RoundingPerformanceObligationTierAdjuster(0.05),
                        new CapPerformanceObligationTierAdjuster(38621.0))),
                new ArrayList<>(),
                1.3,
                33007.2);
    }
}
