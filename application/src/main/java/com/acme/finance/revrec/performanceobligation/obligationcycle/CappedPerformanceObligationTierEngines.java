package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedPerformanceObligationTierEngines {
    private CappedPerformanceObligationTierEngines() {}

    public static CappedPerformanceObligationTierEngine defaultCappedPerformanceObligationTierEngine() {
        return new CappedPerformanceObligationTierEngine(
                new ArrayList<>(List.of(
                        new TieredCappedPerformanceObligationTierAdjuster(
                                new ArrayList<>(List.of(5634.0, 6018.0, 6055.0, 9122.0)),
                                new ArrayList<>(List.of(1.16, 0.84, 1.1, 1.06))),
                        new LabelCappedPerformanceObligationTierAdjuster(
                                new HashMap<>(Map.of("retail", 0.96, "east", 1.14, "central", 1.18))),
                        new CapCappedPerformanceObligationTierAdjuster(18526.0),
                        new MinimumCappedPerformanceObligationTierAdjuster(33.9))),
                new ArrayList<>(),
                0.0,
                64934.1);
    }
}
