package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationBudgetEngines {
    private PerformanceObligationBudgetEngines() {}

    public static PerformanceObligationBudgetEngine defaultPerformanceObligationBudgetEngine() {
        return new PerformanceObligationBudgetEngine(
                new ArrayList<>(List.of(
                        new LocalePerformanceObligationBudgetAdjuster(new HashMap<>(Map.of("retail", 1.03))),
                        new PercentPerformanceObligationBudgetAdjuster(-24.9),
                        new CapPerformanceObligationBudgetAdjuster(49660.0),
                        new RoundingPerformanceObligationBudgetAdjuster(0.05),
                        new TieredPerformanceObligationBudgetAdjuster(
                                new ArrayList<>(List.of(466.0, 659.0)),
                                new ArrayList<>(List.of(1.03, 1.1))))),
                new ArrayList<>(),
                0.7,
                83403.1);
    }
}
