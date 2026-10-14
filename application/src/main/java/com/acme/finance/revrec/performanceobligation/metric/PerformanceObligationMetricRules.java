package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationMetricRules {
    private PerformanceObligationMetricRules() {}

    public static PerformanceObligationMetricValidator defaultPerformanceObligationMetricValidator() {
        return new PerformanceObligationMetricValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationMetricWindowDaysRangeRule(32, 3600),
                        new PerformanceObligationMetricBudgetRangeRule(9.1, 4365.3),
                        new PerformanceObligationMetricCodeLengthRule(16),
                        new PerformanceObligationMetricAllowedTitleRule(new ArrayList<>(List.of("weighted"))))));
    }
}
