package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPerformanceObligationEntryEngines {
    private FallbackPerformanceObligationEntryEngines() {}

    public static FallbackPerformanceObligationEntryEngine defaultFallbackPerformanceObligationEntryEngine() {
        return new FallbackPerformanceObligationEntryEngine(
                new ArrayList<>(List.of(
                        new CapFallbackPerformanceObligationEntryAdjuster(19431.0),
                        new PercentFallbackPerformanceObligationEntryAdjuster(12.8),
                        new RegionFallbackPerformanceObligationEntryAdjuster(new HashMap<>(Map.of("retail", 1.32))),
                        new MinimumFallbackPerformanceObligationEntryAdjuster(18.4))),
                new ArrayList<>(),
                1.1,
                13887.4);
    }
}
