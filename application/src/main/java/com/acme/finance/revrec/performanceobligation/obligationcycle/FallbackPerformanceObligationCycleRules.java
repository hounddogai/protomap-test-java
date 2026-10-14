package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPerformanceObligationCycleRules {
    private FallbackPerformanceObligationCycleRules() {}

    public static FallbackPerformanceObligationCycleValidator defaultFallbackPerformanceObligationCycleValidator() {
        return new FallbackPerformanceObligationCycleValidator(
                new ArrayList<>(List.of(
                        new FallbackPerformanceObligationCycleAllowedTitleRule(new ArrayList<>(List.of("scheduled"))),
                        new FallbackPerformanceObligationCycleRequiredCodeRule(
                                "fallback performance obligation cycle needs a value"),
                        new FallbackPerformanceObligationCycleCapacityRangeRule(255, 1000))));
    }
}
