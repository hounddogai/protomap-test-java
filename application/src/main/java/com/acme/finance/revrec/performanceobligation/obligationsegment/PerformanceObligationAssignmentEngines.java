package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAssignmentEngines {
    private PerformanceObligationAssignmentEngines() {}

    public static PerformanceObligationAssignmentEngine defaultPerformanceObligationAssignmentEngine() {
        return new PerformanceObligationAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingPerformanceObligationAssignmentAdjuster(0.1),
                        new PercentPerformanceObligationAssignmentAdjuster(9.1),
                        new PerformanceObligationAssignmentDiscountOffsetAdjuster(0.7))),
                new ArrayList<>(),
                3.5,
                24372.3);
    }
}
