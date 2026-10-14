package com.acme.finance.revrec.performanceobligation.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationPreferenceEngines {
    private PerformanceObligationPreferenceEngines() {}

    public static PerformanceObligationPreferenceEngine defaultPerformanceObligationPreferenceEngine() {
        return new PerformanceObligationPreferenceEngine(
                new ArrayList<>(List.of(
                        new CategoryPerformanceObligationPreferenceAdjuster(
                                new HashMap<>(Map.of("south", 0.77, "retail", 0.91, "central", 0.71))),
                        new TieredPerformanceObligationPreferenceAdjuster(
                                new ArrayList<>(List.of(5542.0, 6019.0, 9156.0)),
                                new ArrayList<>(List.of(0.89, 0.99, 0.93))),
                        new PercentPerformanceObligationPreferenceAdjuster(-13.2))),
                new ArrayList<>(),
                0.1,
                99946.2);
    }
}
