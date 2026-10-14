package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RollingPerformanceObligationThresholdRules {
    private RollingPerformanceObligationThresholdRules() {}

    public static RollingPerformanceObligationThresholdValidator defaultRollingPerformanceObligationThresholdValidator() {
        return new RollingPerformanceObligationThresholdValidator(
                new ArrayList<>(List.of(
                        new RollingPerformanceObligationThresholdBudgetRangeRule(3.5, 311.5),
                        new RollingPerformanceObligationThresholdDiscountRangeRule(2.2, 547.9),
                        new RollingPerformanceObligationThresholdRequiredCodeRule(
                                "rolling performance obligation threshold needs a value"),
                        new RollingPerformanceObligationThresholdLabelLengthRule(32),
                        new RollingPerformanceObligationThresholdCodeLengthRule(1000))));
    }
}
