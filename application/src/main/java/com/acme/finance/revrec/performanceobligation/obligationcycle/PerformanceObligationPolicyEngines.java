package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationPolicyEngines {
    private PerformanceObligationPolicyEngines() {}

    public static PerformanceObligationPolicyEngine defaultPerformanceObligationPolicyEngine() {
        return new PerformanceObligationPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentPerformanceObligationPolicyAdjuster(8.5),
                        new RoundingPerformanceObligationPolicyAdjuster(0.05),
                        new MinimumPerformanceObligationPolicyAdjuster(15.3),
                        new TieredPerformanceObligationPolicyAdjuster(
                                new ArrayList<>(List.of(1412.0, 4115.0, 8125.0, 9193.0)),
                                new ArrayList<>(List.of(1.07, 0.91, 1.13, 1.01))),
                        new NamePerformanceObligationPolicyAdjuster(new HashMap<>(Map.of("east", 1.16, "central", 0.91))))),
                new ArrayList<>(),
                0.6,
                38765.1);
    }
}
