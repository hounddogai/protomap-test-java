package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationPlanRules {
    private PerformanceObligationPlanRules() {}

    public static PerformanceObligationPlanValidator defaultPerformanceObligationPlanValidator() {
        return new PerformanceObligationPlanValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationPlanCodeLengthRule(120),
                        new PerformanceObligationPlanLabelLengthRule(3600),
                        new PerformanceObligationPlanMarginRangeRule(6.1, 654.3),
                        new PerformanceObligationPlanMaximumRangeRule(0.7, 3584.6))));
    }
}
